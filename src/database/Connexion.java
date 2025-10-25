package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Connexion {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/projet_quiz";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL non trouvé", e);
        }
    }

    public static boolean registerUser(String username, String password, String role) {
        try (Connection connection = getConnection()) {
            PreparedStatement checkUser = connection.prepareStatement(
                "SELECT * FROM user WHERE username = ?"
            );
            checkUser.setString(1, username);
            ResultSet rs = checkUser.executeQuery();
            
            if (rs.next()) {
                JOptionPane.showMessageDialog(null, 
                    "Ce nom d'utilisateur existe déjà", 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
                return false;
            }

            PreparedStatement insertUser = connection.prepareStatement(
                "INSERT INTO user(username, password, role) VALUES(?, ?, ?)"
            );
            insertUser.setString(1, username);
            insertUser.setString(2, password);
            insertUser.setString(3, role);
            insertUser.executeUpdate();
            
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erreur d'inscription: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return false;
        }
    }

    public static User loginUser(String username, String password) {
        try (Connection connection = getConnection()) {
            PreparedStatement stmt = connection.prepareStatement(
                "SELECT * FROM user WHERE username = ? AND password = ?"
            );
            stmt.setString(1, username);
            stmt.setString(2, password);
            
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("role")
                );
            } else {
                JOptionPane.showMessageDialog(null, 
                    "Nom d'utilisateur ou mot de passe incorrect", 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
                return null;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, 
                "Erreur de connexion: " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return null;
        }
    }

    public static boolean saveQuestionCategoryAndAnswersToDatabase(String question, String category,
                                         String[] answers, int correctIndex) {
        try (Connection connection = getConnection()) {
            Category categoryObj = getCategory(category);
            if (categoryObj == null) {
                categoryObj = insertCategory(category);
                if (categoryObj == null) return false;
            }

            Question questionObj = insertQuestion(categoryObj, question);
            if (questionObj == null) return false;

            return insertAnswers(questionObj, answers, correctIndex);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static ArrayList<Question> getQuestions(Category category) {
        ArrayList<Question> questions = new ArrayList<>();
        try (Connection connection = getConnection()) {
            PreparedStatement getQuestionsQuery = connection.prepareStatement(
                "SELECT * FROM QUESTION JOIN CATEGORY " +
                "ON QUESTION.CATEGORY_ID = CATEGORY.CATEGORY_ID " +
                "WHERE CATEGORY.CATEGORY_NAME = ? ORDER BY RAND()"
            );
            getQuestionsQuery.setString(1, category.getCategoryName());

            ResultSet resultSet = getQuestionsQuery.executeQuery();
            while (resultSet.next()) {
                questions.add(new Question(
                    resultSet.getInt("question_id"),
                    resultSet.getInt("category_id"),
                    resultSet.getString("question_text")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return questions;
    }

    private static Question insertQuestion(Category category, String questionText) {
        try (Connection connection = getConnection()) {
            PreparedStatement insertQuestionQuery = connection.prepareStatement(
                "INSERT INTO QUESTION(CATEGORY_ID, QUESTION_TEXT) VALUES(?, ?)",
                Statement.RETURN_GENERATED_KEYS
            );
            insertQuestionQuery.setInt(1, category.getCategoryId());
            insertQuestionQuery.setString(2, questionText);
            insertQuestionQuery.executeUpdate();

            ResultSet resultSet = insertQuestionQuery.getGeneratedKeys();
            if (resultSet.next()) {
                return new Question(resultSet.getInt(1), category.getCategoryId(), questionText);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static Category getCategory(String category) {
        try (Connection connection = getConnection()) {
            PreparedStatement getCategoryQuery = connection.prepareStatement(
                "SELECT * FROM CATEGORY WHERE CATEGORY_NAME = ?"
            );
            getCategoryQuery.setString(1, category);

            ResultSet resultSet = getCategoryQuery.executeQuery();
            if (resultSet.next()) {
                return new Category(resultSet.getInt("category_id"), category);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static ArrayList<String> getCategories() {
        ArrayList<String> categoryList = new ArrayList<>();
        try (Connection connection = getConnection()) {
            Statement getCategoriesQuery = connection.createStatement();
            ResultSet resultSet = getCategoriesQuery.executeQuery("SELECT * FROM CATEGORY");

            while (resultSet.next()) {
                categoryList.add(resultSet.getString("category_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return categoryList;
    }

    private static Category insertCategory(String category) {
        try (Connection connection = getConnection()) {
            PreparedStatement insertCategoryQuery = connection.prepareStatement(
                "INSERT INTO CATEGORY(CATEGORY_NAME) VALUES(?)",
                Statement.RETURN_GENERATED_KEYS
            );
            insertCategoryQuery.setString(1, category);
            insertCategoryQuery.executeUpdate();

            ResultSet resultSet = insertCategoryQuery.getGeneratedKeys();
            if (resultSet.next()) {
                return new Category(resultSet.getInt(1), category);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static ArrayList<Answer> getAnswers(Question question) {
        ArrayList<Answer> answers = new ArrayList<>();
        try (Connection connection = getConnection()) {
            PreparedStatement getAnswersQuery = connection.prepareStatement(
                "SELECT * FROM ANSWER WHERE QUESTION_ID = ? ORDER BY RAND()"
            );
            getAnswersQuery.setInt(1, question.getQuestionId());

            ResultSet resultSet = getAnswersQuery.executeQuery();
            while (resultSet.next()) {
                answers.add(new Answer(
                    resultSet.getInt("idanswer"),
                    question.getQuestionId(),
                    resultSet.getString("answer_text"),
                    resultSet.getBoolean("is_correct")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return answers;
    }

    private static boolean insertAnswers(Question question, String[] answers, int correctIndex) {
        try (Connection connection = getConnection()) {
            PreparedStatement insertAnswerQuery = connection.prepareStatement(
                "INSERT INTO ANSWER(QUESTION_ID, ANSWER_TEXT, IS_CORRECT) VALUES(?, ?, ?)"
            );
            insertAnswerQuery.setInt(1, question.getQuestionId());

            for (int i = 0; i < answers.length; i++) {
                insertAnswerQuery.setString(2, answers[i]);
                insertAnswerQuery.setBoolean(3, i == correctIndex);
                insertAnswerQuery.executeUpdate();
            }
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}