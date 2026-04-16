package data_cookie.session10btth.service;

import data_cookie.session10btth.model.entity.BorrowRecord;

import java.util.List;

public interface BorrowService {
    void save(BorrowRecord record);
    List<BorrowRecord> getAll();
}
