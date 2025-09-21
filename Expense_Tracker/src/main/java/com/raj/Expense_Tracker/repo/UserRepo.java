package com.raj.Expense_Tracker.repo;

import com.raj.Expense_Tracker.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
}
