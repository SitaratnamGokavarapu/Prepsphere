package com.prepsphere.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.prepsphere.model.RevisionTopic;
import com.prepsphere.utility.DBConnection;

public class RevisionDAO {

    public boolean addTopic(RevisionTopic topic) {

        boolean status = false;

       
        try {
        	Connection con = DBConnection.getConnection();
            
            String query = "INSERT INTO revision_topics(user_id,topic_name,priority,target_date,status) VALUES(?,?,?,?,?)";
            
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, topic.getUserId());
            ps.setString(2, topic.getTopicName());
            ps.setString(3, topic.getPriority());
            ps.setDate(4, topic.getTargetDate());
            ps.setString(5, topic.getStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public List<RevisionTopic> getTopicsByUser(int userId) {

        List<RevisionTopic> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM revision_topics WHERE user_id=? ORDER BY target_date";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                RevisionTopic topic = new RevisionTopic();

                topic.setTopicId(rs.getInt("topic_id"));
                topic.setUserId(rs.getInt("user_id"));
                topic.setTopicName(rs.getString("topic_name"));
                topic.setPriority(rs.getString("priority"));
                topic.setTargetDate(rs.getDate("target_date"));
                topic.setStatus(rs.getString("status"));

                list.add(topic);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public RevisionTopic getTopicById(int topicId) {

        RevisionTopic topic = null;

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT * FROM revision_topics WHERE topic_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, topicId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                topic = new RevisionTopic();

                topic.setTopicId(rs.getInt("topic_id"));
                topic.setUserId(rs.getInt("user_id"));
                topic.setTopicName(rs.getString("topic_name"));
                topic.setPriority(rs.getString("priority"));
                topic.setTargetDate(rs.getDate("target_date"));
                topic.setStatus(rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return topic;
    }

    public boolean updateTopic(RevisionTopic topic) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "UPDATE revision_topics SET topic_name=?, priority=?, target_date=?, status=? WHERE topic_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, topic.getTopicName());
            ps.setString(2, topic.getPriority());
            ps.setDate(3, topic.getTargetDate());
            ps.setString(4, topic.getStatus());
            ps.setInt(5, topic.getTopicId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public boolean deleteTopic(int topicId) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "DELETE FROM revision_topics WHERE topic_id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, topicId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}