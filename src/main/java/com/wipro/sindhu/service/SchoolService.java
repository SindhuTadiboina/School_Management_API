package com.wipro.sindhu.service;

import java.util.List;

import com.wipro.sindhu.entities.School;

public interface SchoolService {

    School saveSchool(School school);
    List<School> getAll();
    School getById(long id);
    School updateAddress(long id, String newAddress);

    List<School> getByAddress(String address);       
    List<School> getSchoolsByTeacherExperience(int exp); 
}
