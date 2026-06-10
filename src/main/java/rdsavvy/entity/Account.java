package rdsavvy.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer paidInstallments = 0;

    private Integer remainingInstallments;
    // =========================
    // USER RELATION
    // =========================

    public Integer getPaidInstallments() {
		return paidInstallments;
	}

	public void setPaidInstallments(Integer paidInstallments) {
		this.paidInstallments = paidInstallments;
	}

	public Integer getRemainingInstallments() {
		return remainingInstallments;
	}

	public void setRemainingInstallments(Integer remainingInstallments) {
		this.remainingInstallments = remainingInstallments;
	}

	@ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // =========================
    // ACCOUNT DETAILS
    // =========================

    private String accountNumber;

    private String customerName;

    private String mobile;

    private String email;

    private Double monthlyDeposit;

    private Integer duration;

    private String status;

    // =========================
    // MATURITY DETAILS
    // =========================

    private Integer durationMonths;

    private Double maturityAmount;

    private LocalDate maturityDate;

    // =========================
    // PAYMENT DETAILS
    // =========================

    private LocalDate nextDueDate;

    private String paymentStatus;

    // =========================
    // GETTERS & SETTERS
    // =========================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // USER

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    // ACCOUNT NUMBER

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    // CUSTOMER NAME

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    // MOBILE

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    // EMAIL

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // MONTHLY DEPOSIT

    public Double getMonthlyDeposit() {
        return monthlyDeposit;
    }

    public void setMonthlyDeposit(Double monthlyDeposit) {
        this.monthlyDeposit = monthlyDeposit;
    }

    // DURATION

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    // STATUS

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // DURATION MONTHS

    public Integer getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(Integer durationMonths) {
        this.durationMonths = durationMonths;
    }

    // MATURITY AMOUNT

    public Double getMaturityAmount() {
        return maturityAmount;
    }

    public void setMaturityAmount(Double maturityAmount) {
        this.maturityAmount = maturityAmount;
    }

    // MATURITY DATE

    public LocalDate getMaturityDate() {
        return maturityDate;
    }

    public void setMaturityDate(LocalDate maturityDate) {
        this.maturityDate = maturityDate;
    }

    // NEXT DUE DATE

    public LocalDate getNextDueDate() {
        return nextDueDate;
    }

    public void setNextDueDate(LocalDate nextDueDate) {
        this.nextDueDate = nextDueDate;
    }

    // PAYMENT STATUS

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}