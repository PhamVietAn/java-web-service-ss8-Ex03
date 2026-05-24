package rikkei.edu.ex03.aspect;


import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class PaymentSecurityAspect {

    private final HttpServletRequest request;

    private static final String VALID_OTP = "123456";

    @Before("@annotation(rikkei.edu.ex03.annotation.RequireOtp)")
    public void checkOtp() {
        String otp = request.getHeader("X-OTP");

        if (otp == null || otp.isBlank()) {
            throw new SecurityException("Thiếu mã OTP trong header X-OTP");
        }

        if (!VALID_OTP.equals(otp)) {
            throw new SecurityException("Mã OTP không hợp lệ");
        }
    }

    @Before("@annotation(rikkei.edu.ex03.annotation.RequireManagerApproval)")
    public void checkManagerRole() {
        String role = request.getHeader("X-Role");

        if (role == null || role.isBlank()) {
            throw new SecurityException("Thiếu quyền trong header X-Role");
        }

        if (!"MANAGER".equalsIgnoreCase(role)) {
            throw new SecurityException("Bạn không có quyền hoàn tiền. Yêu cầu quyền MANAGER");
        }
    }
}