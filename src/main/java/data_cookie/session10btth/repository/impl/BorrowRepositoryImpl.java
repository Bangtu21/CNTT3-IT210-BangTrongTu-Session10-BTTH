package data_cookie.session10btth.repository.impl;

import data_cookie.session10btth.model.entity.BorrowRecord;
import data_cookie.session10btth.repository.BorrowRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BorrowRepositoryImpl implements BorrowRepository {
    private static final List<BorrowRecord> list = new ArrayList<>();

    @Override
    public void save(BorrowRecord record) {
        list.add(record);
    }

    @Override
    public List<BorrowRecord> findAll() {
        return list;
    }
}
