package com.example.gymapp.service;

import com.example.gymapp.entity.Activity;
import com.example.gymapp.repository.ActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ActivityService {
    @Autowired
    private ActivityRepository activityRepository;

    public List<Activity> getRecentActivities() {
        return activityRepository.findTop10ByOrderByTimestampDesc();
    }

    public void logActivity(String userName, String action, String details) {
        Activity activity = new Activity();
        activity.setUserName(userName);
        activity.setAction(action);
        activity.setTimestamp(LocalDateTime.now());
        activity.setDetails(details);
        activityRepository.save(activity);
    }
}
