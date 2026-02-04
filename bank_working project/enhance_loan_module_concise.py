import os
from pathlib import Path

def create_loan_module_structure(base_dir):
    """Create the enhanced loan module structure"""
    loan_module = os.path.join(base_dir, 'src', 'main', 'java', 'com', 'bank', 'cashcached', 'loan')
    
    # Create directories for the loan module
    sub_dirs = [
        'controller', 'service', 'repository', 'dto', 'entity', 
        'exception', 'event', 'scheduler', 'util', 'config'
    ]
    
    for sub_dir in sub_dirs:
        os.makedirs(os.path.join(loan_module, sub_dir), exist_ok=True)
    
    create_core_entities(loan_module)
    create_dtos(loan_module)
    create_services(loan_module)
    create_controllers(loan_module)
    
    print("Enhanced loan module structure created successfully.")

def create_core_entities(loan_module):
    """Create core loan entity classes"""
    entities = [
        'LoanApplication.java',
        'LoanProduct.java',
        'LoanRepaymentSchedule.java',
        'LoanDisbursement.java',
        'LoanAccount.java',
        'LoanPayment.java'
    ]
    
    entity_dir = os.path.join(loan_module, 'entity')
    for entity in entities:
        with open(os.path.join(entity_dir, entity), 'w') as f:
            f.write(f"package com.bank.cashcached.loan.entity;\n\n")
            f.write("import lombok.*;\n")
            f.write("import javax.persistence.*;\n")
            f.write("import java.math.BigDecimal;\n")
            f.write("import java.time.LocalDate;\n\n")
            
            class_name = entity.replace('.java', '')
            f.write(f"@Entity\n@Table(name = "{class_name.upper()}")\n")
            f.write("@Data\n@NoArgsConstructor\n@AllArgsConstructor\n")
            f.write(f"public class {class_name} {{\n")
            f.write("    @Id\n    @GeneratedValue(strategy = GenerationType.IDENTITY)\n    private Long id;\n\n")
            
            if 'LoanApplication' in class_name:
                f.write("    private String applicationNumber;\n")
                f.write("    private Long customerId;\n")
                f.write("    private Long productId;\n")
                f.write("    private BigDecimal principalAmount;\n")
                f.write("    private Integer loanTerm;\n")
                f.write("    private String status;\n")
                f.write("    private LocalDate applicationDate;\n")
            
            f.write("}\n")

def create_dtos(loan_module):
    """Create DTO classes"""
    dtos = [
        'LoanApplicationRequest.java',
        'LoanApplicationResponse.java',
        'LoanProductDto.java',
        'LoanRepaymentDto.java',
        'LoanDisbursementDto.java'
    ]
    
    dto_dir = os.path.join(loan_module, 'dto')
    for dto in dtos:
        with open(os.path.join(dto_dir, dto), 'w') as f:
            f.write(f"package com.bank.cashcached.loan.dto;\n\n")
            f.write("import lombok.Data;\n\n")
            f.write("@Data\n")
            f.write(f"public class {dto.replace('.java', '')} {{\n}}\n")

def create_services(loan_module):
    """Create service interfaces and implementations"""
    services = [
        'LoanApplicationService.java',
        'LoanProductService.java',
        'LoanRepaymentService.java',
        'LoanDisbursementService.java'
    ]
    
    service_dir = os.path.join(loan_module, 'service')
    for service in services:
        with open(os.path.join(service_dir, service), 'w') as f:
            f.write(f"package com.bank.cashcached.loan.service;\n\n")
            f.write("public interface " + service.replace('.java', '') + " {\n}\n")

def create_controllers(loan_module):
    """Create REST controllers"""
    controllers = [
        'LoanApplicationController.java',
        'LoanProductController.java',
        'LoanRepaymentController.java',
        'LoanDisbursementController.java'
    ]
    
    controller_dir = os.path.join(loan_module, 'controller')
    for controller in controllers:
        with open(os.path.join(controller_dir, controller), 'w') as f:
            f.write(f"package com.bank.cashcached.loan.controller;\n\n")
            f.write("import org.springframework.web.bind.annotation.*;\n\n")
            f.write("@RestController\n")
            f.write(f"@RequestMapping(\"/api/loans\")\n")
            f.write(f"public class {controller.replace('.java', '')} {{\n}}\n")

if __name__ == "__main__":
    base_dir = os.path.dirname(os.path.abspath(__file__))
    create_loan_module_structure(base_dir)
