package com.navera.navera_backend.services;

import com.navera.navera_backend.abstracts.UserProgressService;
import com.navera.navera_backend.entities.RoadmapTopics;
import com.navera.navera_backend.entities.UserProgress;
import com.navera.navera_backend.entities.Users;
import com.navera.navera_backend.otds.ProgressResponse;
import com.navera.navera_backend.reposotry.RoadmapTopicsRepo;
import com.navera.navera_backend.reposotry.UserProgressRepo;
import com.navera.navera_backend.reposotry.UsersRepo;
import com.navera.navera_backend.shared.CustomResonseException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserProgressServiceImpl implements UserProgressService {
    @Autowired
    private UserProgressRepo userProgressRepo;
    @Autowired
    private RoadmapTopicsRepo roadmapTopicsRepo;
    @Autowired
    private UsersRepo usersRepo;

    @Transactional
    @Override
    public void toggleProgress(Long topicId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        Users user = usersRepo.findOneByUsername(username)
                .orElseThrow(() -> CustomResonseException.ResourseNotFound("User not found"));

        RoadmapTopics topic = roadmapTopicsRepo.findById(topicId)
                .orElseThrow(() -> CustomResonseException.ResourseNotFound("Topic not found"));

        UserProgress progress = userProgressRepo.findOneByUser_UserIdAndRoadmapTopic_RoadmapTopicId(user.getUserId(), topicId)
                .orElse(null);

        if (progress == null) {

            progress = new UserProgress();
            progress.setUser(user);
            progress.setRoadmapTopic(topic);
            progress.setCompleted(true);
        } else {
            progress.setCompleted(
                    !progress.isCompleted()
            );
        }
        progress.setCompletedAt(LocalDateTime.now());
        userProgressRepo.save(progress);
    }

    @Override
    public ProgressResponse getProgressForOneSection(Long roadmapSectionId) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        Users user = usersRepo.findOneByUsername(username)
                .orElseThrow(() -> CustomResonseException.ResourseNotFound("User not found"));

        long completedTopics = userProgressRepo.countByUser_UserIdAndRoadmapTopic_RoadmapSection_RoadmapSectionIdAndCompletedTrue(user.getUserId(), roadmapSectionId);

        long totalTopics = roadmapTopicsRepo.countByRoadmapSection_RoadmapSectionId(roadmapSectionId);

        boolean sectionCompleted = totalTopics > 0 && completedTopics == totalTopics;
        double percentage = totalTopics == 0 ? 0 : (completedTopics * 100.0) / totalTopics;

        return new ProgressResponse((int) completedTopics, (int) totalTopics, percentage, sectionCompleted);
    }

    @Override
    public ProgressResponse getProgressForOneCareerPath(Long careerPathId) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        Users user = usersRepo.findOneByUsername(username)
                .orElseThrow(() -> CustomResonseException.ResourseNotFound("User not found"));


        long completedTopics = userProgressRepo
                .countByUser_UserIdAndRoadmapTopic_RoadmapSection_CareerPath_CareerPathIdAndCompletedTrue(
                        user.getUserId(), careerPathId);

        long totalTopics =
                roadmapTopicsRepo.countByRoadmapSection_CareerPath_CareerPathId(careerPathId);

        boolean sectionCompleted = totalTopics > 0 && completedTopics == totalTopics;

        double percentage = totalTopics == 0 ? 0 : (completedTopics * 100.0) / totalTopics;

        return new ProgressResponse((int) completedTopics, (int) totalTopics, percentage, sectionCompleted);

    }
}
