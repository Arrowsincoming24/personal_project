import os
import shutil
from pathlib import Path

def create_module_structure(base_dir):
    """Create the new module structure"""
    modules = ['loan', 'deposit', 'user', 'common', 'core']
    module_dirs = {
        'loan': ['controller', 'service', 'repository', 'dto', 'entity', 'exception', 'config'],
        'deposit': ['controller', 'service', 'repository', 'dto', 'entity', 'exception'],
        'user': ['controller', 'service', 'repository', 'dto', 'entity', 'exception'],
        'common': ['config', 'exception', 'security', 'util'],
        'core': ['config', 'security', 'util']
    }
    
    # Create base package directory
    base_package = os.path.join(base_dir, 'src', 'main', 'java', 'com', 'bank', 'cashcached')
    
    # Create module directories
    for module in modules:
        module_path = os.path.join(base_package, module)
        os.makedirs(module_path, exist_ok=True)
        
        # Create subdirectories for each module
        for sub_dir in module_dirs.get(module, []):
            os.makedirs(os.path.join(module_path, sub_dir), exist_ok=True)
    
    # Create resources directories
    resources_dir = os.path.join(base_dir, 'src', 'main', 'resources')
    static_dirs = ['css', 'js', 'images', 'fonts']
    for static_dir in static_dirs:
        os.makedirs(os.path.join(resources_dir, 'static', static_dir), exist_ok=True)
    
    print("Module structure created successfully.")

def move_files_to_modules(base_dir):
    """Move files to their respective modules based on their functionality"""
    base_package = os.path.join(base_dir, 'src', 'main', 'java', 'com', 'bank', 'cashcached')
    
    # Define file patterns and their target modules
    file_patterns = {
        'loan': ['*Loan*.java', '*Lending*.java'],
        'deposit': ['*Deposit*.java', '*FD*.java', '*FixedDeposit*.java'],
        'user': ['*User*.java', '*Auth*.java', '*Customer*.java', '*Admin*.java'],
        'common': ['*Config*.java', '*Security*.java', '*Exception*.java', '*Dto*.java',
                  '*Response*.java', '*Request*.java', '*Util*.java', '*Constants*.java'],
    }
    
    # Move files to their respective modules
    for module, patterns in file_patterns.items():
        module_path = os.path.join(base_package, module)
        
        for root, _, files in os.walk(base_package):
            for file in files:
                if any(file.startswith(p.replace('*', '')) or file.endswith(p.replace('*', '')) for p in patterns):
                    src = os.path.join(root, file)
                    dest_dir = os.path.join(module_path, os.path.basename(root))
                    
                    # Create destination directory if it doesn't exist
                    os.makedirs(dest_dir, exist_ok=True)
                    
                    # Move the file
                    shutil.move(src, os.path.join(dest_dir, file))
                    print(f"Moved: {src} -> {os.path.join(dest_dir, file)}")

def update_imports_after_reorg(base_dir):
    """Update imports after reorganization"""
    base_package = os.path.join(base_dir, 'src', 'main', 'java', 'com', 'bank', 'cashcached')
    
    # Map of old package paths to new module paths
    package_mapping = {
        'com.bank.cashcached.controller': {
            'loan': 'com.bank.cashcached.loan.controller',
            'deposit': 'com.bank.cashcached.deposit.controller',
            'user': 'com.bank.cashcached.user.controller'
        },
        'com.bank.cashcached.service': {
            'loan': 'com.bank.cashcached.loan.service',
            'deposit': 'com.bank.cashcached.deposit.service',
            'user': 'com.bank.cashcached.user.service'
        },
        'com.bank.cashcached.repository': {
            'loan': 'com.bank.cashcached.loan.repository',
            'deposit': 'com.bank.cashcached.deposit.repository',
            'user': 'com.bank.cashcached.user.repository'
        },
        'com.bank.cashcached.dto': {
            'loan': 'com.bank.cashcached.loan.dto',
            'deposit': 'com.bank.cashcached.deposit.dto',
            'user': 'com.bank.cashcached.user.dto',
            'common': 'com.bank.cashcached.common.dto'
        },
        'com.bank.cashcached.entity': {
            'loan': 'com.bank.cashcached.loan.entity',
            'deposit': 'com.bank.cashcached.deposit.entity',
            'user': 'com.bank.cashcached.user.entity'
        },
        'com.bank.cashcached.config': {
            'common': 'com.bank.cashcached.common.config',
            'core': 'com.bank.cashcached.core.config'
        },
        'com.bank.cashcached.exception': {
            'common': 'com.bank.cashcached.common.exception',
            'loan': 'com.bank.cashcached.loan.exception',
            'deposit': 'com.bank.cashcached.deposit.exception',
            'user': 'com.bank.cashcached.user.exception'
        },
        'com.bank.cashcached.util': {
            'common': 'com.bank.cashcached.common.util',
            'core': 'com.bank.cashcached.core.util'
        }
    }
    
    # Process all Java files and update imports
    for root, _, files in os.walk(base_package):
        for file in files:
            if file.endswith('.java'):
                file_path = os.path.join(root, file)
                with open(file_path, 'r', encoding='utf-8') as f:
                    content = f.read()
                
                updated = False
                for old_pkg, module_mapping in package_mapping.items():
                    for module_name, new_pkg in module_mapping.items():
                        old_import = f'import {old_pkg}.'
                        new_import = f'import {new_pkg}.'
                        if old_import in content and old_pkg not in new_pkg:
                            content = content.replace(old_import, new_import)
                            updated = True
                
                if updated:
                    with open(file_path, 'w', encoding='utf-8') as f:
                        f.write(content)
                    print(f"Updated imports in: {file_path}")

def main():
    base_dir = os.path.dirname(os.path.abspath(__file__))
    
    print("Creating module structure...")
    create_module_structure(base_dir)
    
    print("\nMoving files to their respective modules...")
    move_files_to_modules(base_dir)
    
    print("\nUpdating imports after reorganization...")
    update_imports_after_reorg(base_dir)
    
    print("\nCode reorganization completed successfully!")

if __name__ == "__main__":
    main()
