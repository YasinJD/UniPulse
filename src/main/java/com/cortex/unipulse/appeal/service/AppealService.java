package com.cortex.unipulse.appeal.service;

import com.cortex.unipulse.appeal.dto.AppealDto;
import com.cortex.unipulse.appeal.dto.CreateAppealRequest;
import com.cortex.unipulse.appeal.dto.UpdateAppealRequest;
import com.cortex.unipulse.appeal.entity.Appeal;
import com.cortex.unipulse.appeal.repository.AppealRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class AppealService {

    private final AppealRepository appealRepository;

    public AppealService(AppealRepository appealRepository) {
        this.appealRepository = appealRepository;
    }

    @Transactional(readOnly = true)
    public List<AppealDto> getAllAppeals() {
        return appealRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public AppealDto getAppealById(UUID id) {
        Appeal appeal = appealRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Обращение с ID " + id + " не найдено"
                ));

        return toDto(appeal);
    }

    @Transactional
    public AppealDto createAppeal(CreateAppealRequest request) {
        Appeal appeal = new Appeal(
                request.message(),
                "Не классифицировано",
                "MEDIUM",
                "OPEN",
                request.building(),
                "Не назначено"
        );

        Appeal savedAppeal = appealRepository.save(appeal);

        return toDto(savedAppeal);
    }


    @Transactional
    public AppealDto updateAppeal(UUID id, UpdateAppealRequest request) {
        Appeal appeal = appealRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Обращение с ID " + id + " не найдено"
                ));

        appeal.setMessage(request.message());
        appeal.setCategory(request.category());
        appeal.setPriority(request.priority());
        appeal.setStatus(request.status());
        appeal.setBuilding(request.building());
        appeal.setResponsibleDepartment(request.responsibleDepartment());

        return toDto(appeal);
    }


    private AppealDto toDto(Appeal appeal) {
        return new AppealDto(
                appeal.getId(),
                appeal.getMessage(),
                appeal.getCategory(),
                appeal.getPriority(),
                appeal.getStatus(),
                appeal.getBuilding(),
                appeal.getResponsibleDepartment(),
                appeal.getCreatedAt()
        );
    }
}
