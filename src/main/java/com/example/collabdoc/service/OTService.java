package com.example.collabdoc.service;

import com.example.collabdoc.model.dto.OperationDto;
import com.example.collabdoc.model.engine.OperationType;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OTService {

    /**
     * Transforms operation 'a' relative to operation 'b' such that
     * applying 'b' then 'a_transformed' results in the same state
     * as 'a' then 'b_transformed'.
     */
    public OperationDto transform(OperationDto a, OperationDto b) {
        OperationDto transformed = new OperationDto();
        transformed.setDocumentId(a.getDocumentId());
        transformed.setOp(a.getOp());
        transformed.setVersion(a.getVersion() + 1);
        transformed.setCharVal(a.getCharVal());

        int posA = a.getPos();
        int posB = b.getPos();

        if (a.getOp() == OperationType.INSERT && b.getOp() == OperationType.INSERT) {
            if (posA < posB) {
                transformed.setPos(posA);
            } else {
                transformed.setPos(posA + 1);
            }
        } else if (a.getOp() == OperationType.INSERT && b.getOp() == OperationType.DELETE) {
            if (posA <= posB) {
                transformed.setPos(posA);
            } else {
                transformed.setPos(posA - 1);
            }
        } else if (a.getOp() == OperationType.DELETE && b.getOp() == OperationType.INSERT) {
            if (posA < posB) {
                transformed.setPos(posA);
            } else {
                transformed.setPos(posA + 1);
            }
        } else if (a.getOp() == OperationType.DELETE && b.getOp() == OperationType.DELETE) {
            if (posA < posB) {
                transformed.setPos(posA);
            } else if (posA > posB) {
                transformed.setPos(posA - 1);
            } else {
                // Both deleting same character. Result is No-Op.
                return null;
            }
        }

        return transformed;
    }

    public OperationDto rebase(OperationDto op, List<OperationDto> history) {
        OperationDto current = op;
        for (OperationDto historicOp : history) {
            if (current == null)
                return null;
            current = transform(current, historicOp);
        }
        return current;
    }
}
