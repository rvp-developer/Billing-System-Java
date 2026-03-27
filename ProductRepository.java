package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>
{
    // இதுதான் மேஜிக்! நீங்கள் கோட் எழுதாமலேயே
    // save(), findAll(), deleteById() போன்ற வசதிகளை இது தரும்.
}