<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>EduLearn - Online Education Platform</title>
    <style>
        body { font-family: 'Open Sans', sans-serif; margin: 0; padding: 0; background: #f0f4f8; }
        .header { background: linear-gradient(135deg, #6366f1, #8b5cf6); color: white; padding: 30px; text-align: center; }
        .container { max-width: 1200px; margin: 25px auto; padding: 25px; }
        .stats-bar { display: flex; gap: 30px; background: white; padding: 25px; border-radius: 12px; margin-bottom: 30px; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }
        .stat-item { text-align: center; flex: 1; }
        .stat-number { font-size: 2.5em; color: #6366f1; font-weight: bold; }
        .stat-label { color: #666; margin-top: 8px; }
        .course-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(320px, 1fr)); gap: 25px; }
        .course-card { background: white; padding: 25px; border-radius: 15px; box-shadow: 0 4px 12px rgba(0,0,0,0.1); }
        .course-image { height: 160px; background: linear-gradient(135deg, #6366f1, #a78bfa); border-radius: 10px; display: flex; align-items: center; justify-content: center; font-size: 4em; margin-bottom: 20px; }
        .course-title { font-size: 1.3em; font-weight: bold; color: #333; margin-bottom: 10px; }
        .course-instructor { color: #666; margin-bottom: 15px; }
        .course-meta { display: flex; gap: 15px; margin-bottom: 15px; color: #888; }
        .enroll-btn { background: #6366f1; color: white; padding: 12px 25px; border: none; border-radius: 8px; cursor: pointer; width: 100%; font-size: 16px; }
        .progress-bar { height: 8px; background: #e5e7eb; border-radius: 4px; margin: 15px 0; }
        .progress-fill { height: 100%; background: #6366f1; border-radius: 4px; }
    </style>
</head>
<body>
    <div class="header">
        <h1>📚 EduLearn Platform</h1>
        <p>Unlock Your Potential with World-Class Education</p>
    </div>
    <div class="container">
        <div class="stats-bar">
            <div class="stat-item">
                <div class="stat-number">12,456</div>
                <div class="stat-label">Active Students</div>
            </div>
            <div class="stat-item">
                <div class="stat-number">856</div>
                <div class="stat-label">Courses Available</div>
            </div>
            <div class="stat-item">
                <div class="stat-number">234</div>
                <div class="stat-label">Expert Instructors</div>
            </div>
            <div class="stat-item">
                <div class="stat-number">98%</div>
                <div class="stat-label">Success Rate</div>
            </div>
        </div>
        <h2>Continue Learning</h2>
        <div class="course-grid">
            <div class="course-card">
                <div class="course-image">💻</div>
                <div class="course-title">Full Stack Web Development</div>
                <div class="course-instructor">Dr. Sarah Mitchell</div>
                <div class="course-meta">
                    <span>📚 24 Lessons</span>
                    <span>⏱️ 12 Hours</span>
                </div>
                <div class="progress-bar">
                    <div class="progress-fill" style="width: 65%;"></div>
                </div>
                <p style="color: #666; font-size: 0.9em;">65% Complete</p>
                <button class="enroll-btn">Continue Course</button>
            </div>
            <div class="course-card">
                <div class="course-image">🤖</div>
                <div class="course-title">Machine Learning Fundamentals</div>
                <div class="course-instructor">Prof. James Chen</div>
                <div class="course-meta">
                    <span>📚 32 Lessons</span>
                    <span>⏱️ 18 Hours</span>
                </div>
                <div class="progress-bar">
                    <div class="progress-fill" style="width: 30%;"></div>
                </div>
                <p style="color: #666; font-size: 0.9em;">30% Complete</p>
                <button class="enroll-btn">Continue Course</button>
            </div>
        </div>
        <h2 style="margin-top: 40px;">Recommended Courses</h2>
        <div class="course-grid">
            <div class="course-card">
                <div class="course-image">📊</div>
                <div class="course-title">Data Science with Python</div>
                <div class="course-instructor">Dr. Emily Watson</div>
                <div class="course-meta">
                    <span>📚 28 Lessons</span>
                    <span>⏱️ 15 Hours</span>
                    <span>⭐ 4.9 Rating</span>
                </div>
                <button class="enroll-btn">Enroll Now</button>
            </div>
            <div class="course-card">
                <div class="course-image">🎨</div>
                <div class="course-title">UI/UX Design Masterclass</div>
                <div class="course-instructor">Alex Rivera</div>
                <div class="course-meta">
                    <span>📚 20 Lessons</span>
                    <span>⏱️ 10 Hours</span>
                    <span>⭐ 4.8 Rating</span>
                </div>
                <button class="enroll-btn">Enroll Now</button>
            </div>
        </div>
    </div>
</body>
</html>
