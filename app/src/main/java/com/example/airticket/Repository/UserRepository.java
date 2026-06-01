package com.example.airticket.Repository;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import com.example.airticket.Database.AppDatabase;
import com.example.airticket.Database.UserDao;
import com.example.airticket.Model.UserEntity;

import org.mindrot.jbcrypt.BCrypt;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UserRepository {
    private final UserDao userDao;
    private final ExecutorService executorService;
    private final Handler mainThreadHandler;

    public UserRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        this.userDao = db.userDao();
        this.executorService = Executors.newSingleThreadExecutor();
        this.mainThreadHandler = new Handler(Looper.getMainLooper());
    }

    public interface AuthCallback {
        void onSuccess(UserEntity user);
        void onError(String message);
    }

    public void signup(String name, String email, String password, AuthCallback callback) {
        executorService.execute(() -> {
            UserEntity existingUser = userDao.getUserByEmail(email);
            if (existingUser != null) {
                mainThreadHandler.post(() -> callback.onError("User already exists"));
                return;
            }

            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
            UserEntity newUser = new UserEntity(name, email, hashedPassword, false);
            userDao.insertUser(newUser);

            mainThreadHandler.post(() -> callback.onSuccess(newUser));
        });
    }

    public void login(String email, String password, AuthCallback callback) {
        executorService.execute(() -> {
            UserEntity user = userDao.getUserByEmail(email);
            if (user != null && BCrypt.checkpw(password, user.getPasswordHash())) {
                // For simplified single-session offline first, we ensure this user is the only one in DB or marked as active
                // In this implementation, insertUser replaces if conflict, but here we just return the user.
                mainThreadHandler.post(() -> callback.onSuccess(user));
            } else {
                mainThreadHandler.post(() -> callback.onError("Invalid email or password"));
            }
        });
    }

    public void getLoggedInUser(AuthCallback callback) {
        executorService.execute(() -> {
            UserEntity user = userDao.getLoggedInUser();
            mainThreadHandler.post(() -> {
                if (user != null) {
                    callback.onSuccess(user);
                } else {
                    callback.onError("No user logged in");
                }
            });
        });
    }

    public void logout(Runnable onComplete) {
        executorService.execute(() -> {
            userDao.logout();
            mainThreadHandler.post(onComplete);
        });
    }
}
