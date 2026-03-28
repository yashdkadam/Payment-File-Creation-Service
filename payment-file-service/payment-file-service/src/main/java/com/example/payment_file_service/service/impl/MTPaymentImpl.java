package com.example.payment_file_service.service.impl;

import com.example.payment_file_service.dto.MTPaymentDto;
import com.example.payment_file_service.entity.MTPayment;
import com.example.payment_file_service.mapper.MTPaymentMapper;
import com.example.payment_file_service.repository.MTPaymentRepository;
import com.example.payment_file_service.service.IMTPaymentService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.payment_file_service.exception.ResourceNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class MTPaymentImpl implements IMTPaymentService {
    private MTPaymentRepository mtPaymentRepository;

    @Override
    public void createMTPayment(MTPaymentDto mtPaymentDto){
        MTPayment mtPayment = MTPaymentMapper.toEntity(mtPaymentDto);

        mtPaymentRepository.save(mtPayment);
    }

    @Override
    public List<MTPaymentDto> fetchMTPayments(){
        List<MTPayment> mtPayments = mtPaymentRepository.findAll();

        List<MTPaymentDto> mtpaymentdtos = new ArrayList<>();

        for(MTPayment m: mtPayments){
            MTPaymentDto mtPaymentDto = new MTPaymentDto();
            mtPaymentDto = MTPaymentMapper.toDto(m);
            mtpaymentdtos.add(mtPaymentDto);
        }

        return mtpaymentdtos;
    }

    @Override
    public List<MTPaymentDto> fetchMTPaymentsByStatus(){
        List<MTPayment> mtPayments = mtPaymentRepository.findByStatus("N");

        List<MTPaymentDto> mtpaymentdtos = new ArrayList<>();

        for(MTPayment m: mtPayments){
            MTPaymentDto mtPaymentDto = new MTPaymentDto();
            mtPaymentDto = MTPaymentMapper.toDto(m);
            mtpaymentdtos.add(mtPaymentDto);
        }

        return mtpaymentdtos;
    }

    @Override
    public MTPaymentDto fetchMTPayment(Long id){
        Optional<MTPayment> mtpayment = mtPaymentRepository.findById(id);
        MTPaymentDto mtPaymentDto = MTPaymentMapper.toDto(mtpayment.orElse(null));
        return mtPaymentDto;
    }

    public boolean updateMTPayment(MTPaymentDto mtPaymentDto){
        boolean isUpdated = false;
        if(mtPaymentDto != null){
            MTPayment mtpayment = mtPaymentRepository.findById(mtPaymentDto.getId()).orElseThrow(
                    () -> new ResourceNotFoundException("MTPayment", "id", mtPaymentDto.getId().toString()
                    ));
            mtpayment = MTPaymentMapper.toEntity(mtPaymentDto);
            mtPaymentRepository.save(mtpayment);
            isUpdated = true;
        }
        return isUpdated;
    }


}
