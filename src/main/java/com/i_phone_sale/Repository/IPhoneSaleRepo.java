package com.i_phone_sale.Repository;

import com.i_phone_sale.entity.IPhoneSale;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface IPhoneSaleRepo extends JpaRepository<IPhoneSale, Long> {
    public List<IPhoneSale> findByPhoneModel(String phoneModel);
}
