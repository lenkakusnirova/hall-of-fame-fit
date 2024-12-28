package cz.cvut.fit.tjv.hall_of_fame.controller.mapper;

public interface MapperInterface<Entity, Dto> {
    Dto toDto(Entity entity);
    Entity toEntity(Dto dto);
}
