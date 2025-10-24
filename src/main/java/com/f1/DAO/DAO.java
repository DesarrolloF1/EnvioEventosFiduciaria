/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.f1.DAO;

import java.util.List;

/**
 *
 * @author jljg
 */
interface DAO<T, K> {

    public int add(T a);

    public boolean edit(T a);

    public boolean delete(T a);

    public List<T> getAll();

    public T getById(K id);
}
