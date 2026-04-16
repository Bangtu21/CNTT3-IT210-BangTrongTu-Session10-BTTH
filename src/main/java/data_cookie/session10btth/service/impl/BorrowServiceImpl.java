package data_cookie.session10btth.service.impl;

import data_cookie.session10btth.model.entity.BorrowRecord;
import data_cookie.session10btth.repository.BorrowRepository;
import data_cookie.session10btth.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BorrowServiceImpl implements BorrowService {
    @Autowired
    private BorrowRepository repo;

    @Override
    public void save(BorrowRecord record) {
        repo.save(record);
    }

    @Override
    public List<BorrowRecord> getAll() {
        return repo.findAll();
    }
}
