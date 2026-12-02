package com.example.practice.service;

import com.example.practice.model.request.PaymentRequestModel;
import com.example.practice.model.response.CheckAccountResponseModel;
import com.example.practice.model.response.ContactModel;
import com.example.practice.model.response.DebtModel;
import com.example.practice.model.response.PaymentResponseModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
public class IntegrationService {

    @Value("${delay}")
    private Integer delay;

    public CheckAccountResponseModel checkAccountData(String acc, Integer days) {
        String[] description = new String[]{"parking", "car", "home", "technic", "phone", "pet", "gift"};
        Random random = new Random();
        boolean blocked = random.nextBoolean();
        boolean vip = (Integer.parseInt(acc) % 10) % 2 != 0;

        CheckAccountResponseModel model = new CheckAccountResponseModel();
        model.setAccount(acc);
        model.setInn(acc + "111");
        model.setVipClient(vip);
        model.setBlocked(blocked);

        ArrayList<DebtModel> debtList = new ArrayList<>();
        for (int i = 0; i < days; i++) {
            DebtModel debt = new DebtModel();
            debt.setSum(random.nextInt(5000));
            debt.setDescription(description[random.nextInt(7)]);

            debtList.add(debt);
        }
        model.setDebt(debtList);

        return model;
    }

    public PaymentResponseModel getPaymentConfirmation(PaymentRequestModel model, int bankCode) {
        PaymentResponseModel responseModel = new PaymentResponseModel();
        ContactModel contactModel = new ContactModel();

        contactModel.setName("HL pay company");
        contactModel.setTelecom(generateTelecomList(bankCode));
        List<ContactModel> contactModelResponse = List.of(contactModel);

        responseModel.setTransactionId(model.getTransactionId());
        responseModel.setBankBik("1234567890");
        responseModel.setStatus("accepted");
        responseModel.setContact(contactModelResponse);

        return responseModel;
    }

    public void timeout() {
        try {
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }

    private List<String> generateTelecomList(int bankCode) {
        int sum = 0;
        ArrayList<String> telecomList = new ArrayList<>();

        while (bankCode > 0) {
            sum += bankCode % 10;
            bankCode /= 10;
        }
        for (int i = 0; i < sum; i++) {
            String telecomElement = UUID.randomUUID().toString().substring(0, 7);
            telecomList.add(telecomElement);
        }

        return telecomList;
    }


}
