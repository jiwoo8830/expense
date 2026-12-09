package com.mysite.expense.service;

import com.mysite.expense.dto.ExpenseDTO;
import com.mysite.expense.dto.UserDTO;
import com.mysite.expense.entity.Expense;
import com.mysite.expense.entity.User;
import com.mysite.expense.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepo;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final UserService userService;

    //새 유저 저장
    public void save(UserDTO userDTO) {
        userDTO.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        User user = mapToEntity(userDTO);
        user.setUserId(UUID.randomUUID().toString());//랜덤 유저 ID 생성
        userRepo.save(user);
    }

    // UserId => User
    private User mapToEntity(UserDTO userDTO) {
        return modelMapper.map(userDTO, User.class);
    }

    // 인증된 유저를 가져오기 (로그인 됐을 때)
    public User getLoggedInUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String loginUserEmail = auth.getName();
        return userRepo.findByEmail(loginUserEmail).orElseThrow(()->
                new UsernameNotFoundException("이메일을 찾을수 없습니다"));
    }

    public ExpenseDTO saveExpenseDetails(ExpenseDTO expenseDTO) throws ParseException {
        // 1. DTO => Entity
        Expense expense = mapToEntity(expenseDTO);
        expense.setUser(userService.getLoggedInUser()); // 로그인된 유저를 입력
        // 2. DB에 저장
        expense = expRepo.save(expense);
        // 3. Entity => DTO
        return mapToDTO(expense);
    }
}