package com.example.DAO;


import com.example.entity.Tutorial;
import com.example.exception.DatabaseOperationsException;
import com.example.exception.TutorialNotFoundException;

import java.util.ArrayList;

public interface TutorialDAO {
    void addTutorial(Tutorial tutorial) throws DatabaseOperationsException;
    Tutorial getTutorialById(int id) throws TutorialNotFoundException, DatabaseOperationsException;
    ArrayList<Tutorial> getAllTutorials() throws DatabaseOperationsException;
    void updateTutorial(Tutorial tutorial) throws TutorialNotFoundException, DatabaseOperationsException;
    void deleteTutorial(int id) throws TutorialNotFoundException, DatabaseOperationsException;
}






