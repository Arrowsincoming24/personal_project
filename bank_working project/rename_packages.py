import os
import re

def update_file_content(file_path):
    with open(file_path, 'r', encoding='utf-8') as file:
        content = file.read()
    
    # Update package declarations and imports
    updated_content = re.sub(
        r'package\s+com\.bank\.fdsimulator', 
        'package com.bank.cashcached', 
        content
    )
    
    # Update Spring Boot main class annotations
    updated_content = re.sub(
        r'@SpringBootApplication\s*\(\s*basePackages\s*=\s*\{\s*["\']com\.bank\.fdsimulator',
        '@SpringBootApplication(basePackages = {"com.bank.cashcached"',
        updated_content
    )
    
    # Update component scan annotations
    updated_content = re.sub(
        r'@ComponentScan\s*\(\s*basePackages\s*=\s*["\']com\.bank\.fdsimulator',
        '@ComponentScan(basePackages = "com.bank.cashcached"',
        updated_content
    )
    
    # Update entity scan annotations
    updated_content = re.sub(
        r'@EntityScan\s*\(\s*basePackages\s*=\s*["\']com\.bank\.fdsimulator',
        '@EntityScan(basePackages = "com.bank.cashcached"',
        updated_content
    )
    
    # Update JPA repository scan annotations
    updated_content = re.sub(
        r'@EnableJpaRepositories\s*\(\s*basePackages\s*=\s*["\']com\.bank\.fdsimulator',
        '@EnableJpaRepositories(basePackages = "com.bank.cashcached"',
        updated_content
    )
    
    if content != updated_content:
        with open(file_path, 'w', encoding='utf-8') as file:
            file.write(updated_content)
        print(f"Updated: {file_path}")

def process_directory(directory):
    for root, dirs, files in os.walk(directory):
        # Skip hidden directories like .git, .idea, etc.
        dirs[:] = [d for d in dirs if not d.startswith('.')]
        
        for file in files:
            if file.endswith(('.java', '.xml', '.properties', '.html')):
                file_path = os.path.join(root, file)
                update_file_content(file_path)

if __name__ == "__main__":
    project_root = os.path.dirname(os.path.abspath(__file__))
    src_dir = os.path.join(project_root, 'src')
    process_directory(src_dir)
    
    # Rename the directories
    old_package_path = os.path.join(project_root, 'src', 'main', 'java', 'com', 'bank', 'fdsimulator')
    new_package_path = os.path.join(project_root, 'src', 'main', 'java', 'com', 'bank', 'cashcached')
    
    if os.path.exists(old_package_path):
        os.rename(old_package_path, new_package_path)
        print(f"Renamed directory: {old_package_path} -> {new_package_path}")
    
    print("Package renaming and reference updates completed.")
