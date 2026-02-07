package ec.edu.espe.service;

import ec.edu.espe.dto.ClienteDTO;
import ec.edu.espe.model.Cliente;
import ec.edu.espe.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClienteService {
    
    @Autowired
    private ClienteRepository clienteRepository;
    
    public List<ClienteDTO> getAllClientes() {
        return clienteRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public ClienteDTO getClienteById(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente not found with id: " + id));
        return convertToDTO(cliente);
    }
    
    public ClienteDTO getClienteByIdentificacion(String identificacion) {
        Cliente cliente = clienteRepository.findByIdentificacion(identificacion)
                .orElseThrow(() -> new RuntimeException("Cliente not found with identificación: " + identificacion));
        return convertToDTO(cliente);
    }
    
    public ClienteDTO createCliente(ClienteDTO clienteDTO) {
        if (clienteRepository.existsByIdentificacion(clienteDTO.getIdentificacion())) {
            throw new RuntimeException("Cliente already exists with identificación: " + clienteDTO.getIdentificacion());
        }
        
        if (clienteDTO.getEmail() != null && clienteRepository.existsByEmail(clienteDTO.getEmail())) {
            throw new RuntimeException("Cliente already exists with email: " + clienteDTO.getEmail());
        }
        
        Cliente cliente = convertToEntity(clienteDTO);
        Cliente savedCliente = clienteRepository.save(cliente);
        return convertToDTO(savedCliente);
    }
    
    public ClienteDTO updateCliente(Long id, ClienteDTO clienteDTO) {
        Cliente existingCliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente not found with id: " + id));
        
        // Check if identificacion is being changed and if new identificacion already exists
        if (!existingCliente.getIdentificacion().equals(clienteDTO.getIdentificacion()) && 
            clienteRepository.existsByIdentificacion(clienteDTO.getIdentificacion())) {
            throw new RuntimeException("Cliente already exists with identificación: " + clienteDTO.getIdentificacion());
        }
        
        // Check if email is being changed and if new email already exists
        if (clienteDTO.getEmail() != null && !existingCliente.getEmail().equals(clienteDTO.getEmail()) && 
            clienteRepository.existsByEmail(clienteDTO.getEmail())) {
            throw new RuntimeException("Cliente already exists with email: " + clienteDTO.getEmail());
        }
        
        // Update fields
        existingCliente.setNombres(clienteDTO.getNombres());
        existingCliente.setIdentificacion(clienteDTO.getIdentificacion());
        existingCliente.setEmail(clienteDTO.getEmail());
        existingCliente.setTelefono(clienteDTO.getTelefono());
        
        Cliente updatedCliente = clienteRepository.save(existingCliente);
        return convertToDTO(updatedCliente);
    }
    
    public void deleteCliente(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente not found with id: " + id));
        clienteRepository.delete(cliente);
    }
    
    private ClienteDTO convertToDTO(Cliente cliente) {
        ClienteDTO dto = new ClienteDTO();
        dto.setId(cliente.getId());
        dto.setNombres(cliente.getNombres());
        dto.setIdentificacion(cliente.getIdentificacion());
        dto.setEmail(cliente.getEmail());
        dto.setTelefono(cliente.getTelefono());
        dto.setCreatedAt(cliente.getCreatedAt());
        dto.setUpdatedAt(cliente.getUpdatedAt());
        return dto;
    }
    
    private Cliente convertToEntity(ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNombres(dto.getNombres());
        cliente.setIdentificacion(dto.getIdentificacion());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefono(dto.getTelefono());
        return cliente;
    }
}
