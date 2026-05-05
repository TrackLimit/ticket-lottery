package com.example.ticket_lottery;

import org.springframework.boot.SpringApplication;

public class TestTicketLotteryApplication {

	public static void main(String[] args) {
		SpringApplication.from(TicketLotteryApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
