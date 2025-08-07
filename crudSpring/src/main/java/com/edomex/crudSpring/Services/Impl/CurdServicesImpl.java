package com.edomex.crudSpring.Services.Impl;

import com.edomex.crudSpring.Services.CrudServices;
import com.edomex.crudSpring.Models.Curd_Java;
import org.springframework.stereotype.Service;
import com.edomex.crudSpring.Repository.CrudRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class CurdServicesImpl implements CrudServices {
    @Autowired
    private CrudRepository crudRepository;
}
