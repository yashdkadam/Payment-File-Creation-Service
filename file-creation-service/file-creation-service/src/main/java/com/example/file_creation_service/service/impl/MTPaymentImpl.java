package com.example.file_creation_service.service.impl;

import com.example.file_creation_service.service.IMTPaymentService;
import org.springframework.stereotype.Service;
import com.example.file_creation_service.dto.MTPaymentDto;

import java.time.LocalDate;

@Service
public class MTPaymentImpl implements IMTPaymentService {

    private String formatDate(LocalDate date) {
        return date.toString().replace("-", "").substring(2);
        // yyyy-MM-dd → yyMMdd
    }

    private String generateMT103(MTPaymentDto dto) {

        return "{1:F01" + dto.getSenderBic() + "XXXX0000000000}" +
                "{2:I103" + dto.getReceiverBic() + "XXXXN}" +
                "{4:\n" +
                ":20:" + dto.getTransactionReference() + "\n" +
                ":23B:CRED\n" +
                ":32A:" + formatDate(dto.getValueDate()) +
                dto.getCurrency() +
                dto.getAmount() + "\n" +
                ":50K:" + dto.getOrderingCustomerName() + "\n" +
                dto.getOrderingCustomerAddress() + "\n" +
                ":59:" + dto.getBeneficiaryCustomerName() + "\n" +
                ":70:" + dto.getRemittanceInformation() + "\n" +
                ":71A:" + dto.getDetailsOfCharges() + "\n" +
                "-}";
    }

    private String generateMT202(MTPaymentDto dto) {

        return "{1:F01" + dto.getSenderBic() + "XXXX0000000000}" +
                "{2:I202" + dto.getReceiverBic() + "XXXXN}" +
                "{4:\n" +
                ":20:" + dto.getTransactionReference() + "\n" +
                ":32A:" + formatDate(dto.getValueDate()) +
                dto.getCurrency() +
                dto.getAmount() + "\n" +
                ":52A:" + dto.getOrderingInstitutionBic() + "\n" +
                ":58A:" + dto.getBeneficiaryInstitutionBic() + "\n" +
                "-}";
    }

    private String generateMT202COV(MTPaymentDto dto) {

        return "{1:F01" + dto.getSenderBic() + "XXXX0000000000}" +
                "{2:I202" + dto.getReceiverBic() + "XXXXN}" +
                "{4:\n" +
                ":20:" + dto.getTransactionReference() + "\n" +
                ":21:" + dto.getRelatedReference() + "\n" +
                ":32A:" + formatDate(dto.getValueDate()) +
                dto.getCurrency() +
                dto.getAmount() + "\n" +
                ":50K:" + dto.getUnderlyingCustomerName() + "\n" +
                ":59:" + dto.getBeneficiaryCustomerName() + "\n" +
                ":70:" + dto.getUnderlyingRemittanceInfo() + "\n" +
                "-}";
    }

    public String generateFile(MTPaymentDto dto) {

        switch (dto.getMessageType()) {
            case "MT103":
                return generateMT103(dto);
            case "MT202":
                return generateMT202(dto);
            case "MT202COV":
                return generateMT202COV(dto);
            default:
                throw new RuntimeException("Unsupported message type");
        }
    }
}
