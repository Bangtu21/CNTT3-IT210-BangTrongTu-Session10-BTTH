package data_cookie.session10btth.repository;

import data_cookie.session10btth.model.entity.BorrowRecord;

import java.util.List;

public interface BorrowRepository {
    void save(BorrowRecord record);
    List<BorrowRecord> findAll();
}
