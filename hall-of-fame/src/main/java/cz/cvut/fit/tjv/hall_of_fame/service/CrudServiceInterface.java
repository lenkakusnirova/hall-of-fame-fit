package cz.cvut.fit.tjv.hall_of_fame.service;

public interface CrudServiceInterface<Entity, ID> {
    Entity create(Entity entity);
    Entity findById(ID id);
    Iterable<Entity> findAll();
    Entity update(Entity entity);
    void delete(ID id);
}
