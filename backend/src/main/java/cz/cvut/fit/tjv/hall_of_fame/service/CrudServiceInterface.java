package cz.cvut.fit.tjv.hall_of_fame.service;

import java.util.List;

public interface CrudServiceInterface<Entity, ID> {
    Entity create(Entity entity);
    Entity findById(ID id);
    List<Entity> findAll();
    Entity update(Entity entity);
    void delete(ID id);
}
