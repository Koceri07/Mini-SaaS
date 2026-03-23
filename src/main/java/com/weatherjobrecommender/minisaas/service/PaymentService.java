package com.weatherjobrecommender.minisaas.service;

import com.weatherjobrecommender.minisaas.entity.DebtEntity;
import com.weatherjobrecommender.minisaas.entity.PaymentEntity;
import com.weatherjobrecommender.minisaas.mapper.PaymentMapper;
import com.weatherjobrecommender.minisaas.model.enums.Status;
import com.weatherjobrecommender.minisaas.model.exception.AlreadyExistException;
import com.weatherjobrecommender.minisaas.model.exception.BusinessException;
import com.weatherjobrecommender.minisaas.model.exception.NotFoundException;
import com.weatherjobrecommender.minisaas.model.exception.OverPaymentException;
import com.weatherjobrecommender.minisaas.model.request.CreatePaymentRequest;
import com.weatherjobrecommender.minisaas.model.response.ApiResponse;
import com.weatherjobrecommender.minisaas.repository.DebtRepository;
import com.weatherjobrecommender.minisaas.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final DebtRepository debtRepository;


    @Transactional
    public ApiResponse addPayment(CreatePaymentRequest request, Long businessId){
        log.info("Action.addPayment.start for paymentId {}",request.getId());
        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Amount must be positive");

        }

        var debtId = request.getDebtRequest().getId();
        businessId = request.getDebtRequest().getCustomerRequest().getBusinessRequest().getId();

        var debt = debtRepository
                .findByIdAndCustomerEntity_BusinessEntity_Id(debtId, businessId)
                        .orElseThrow(() -> new NotFoundException("Id Not found"));

        BigDecimal totalPaid = paymentRepository.sumByDebtId(debt.getId());
        BigDecimal remaining = debt.getAmount().subtract(totalPaid);

        if (remaining.compareTo(BigDecimal.ZERO) <= 0){
            throw new AlreadyExistException("Debt already paid");
        }

        if (request.getAmount().compareTo(remaining) > 0){
            throw new OverPaymentException("Overpayment not allowed");
        }

        var payment = PaymentMapper.INSTANCE.toEntity(request);

        //PaymentEntity payment = new PaymentEntity();
        payment.setDebtEntity(debt);
        payment.setAmount(request.getAmount());
        payment.setPaymentDate(LocalDateTime.now());

        PaymentEntity savedPayment = paymentRepository.save(payment);

        updateDebtStatus(debt);

        ApiResponse apiResponse = new ApiResponse(savedPayment);

        log.info("Action.addPayment.end for paymentId {}",request.getId());
        return apiResponse;
    }

    private void updateDebtStatus(DebtEntity debt){
        log.info("Action.updateDebtStatus.start for id {}", debt.getId());

        BigDecimal paid = paymentRepository.sumByDebtId(debt.getId());

        if (paid.compareTo(debt.getAmount()) >= 0){
            debt.setStatus(Status.PAID);
        }
        else if (LocalDate.now().isAfter(debt.getDueDate())) {
            debt.setStatus(Status.OVERDUE);
        }
        else {
            debt.setStatus(Status.OPEN);
        }

        log.info("Action.updateDebtStatus.end for id {}", debt.getId());
    }
}
