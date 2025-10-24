package com.main.demo.jpa06txnmanagement.runners;


import com.main.demo.jpa06txnmanagement.services.IAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
@Profile("TxnRunner")
public class TxnRunner implements CommandLineRunner {

    private final IAccountService accountService;

    @Override
    public void run(String... args) throws Exception {
        String msg =accountService.transferMoney(1001,1006 ,5000);
        System.out.println(msg);

    }



}
