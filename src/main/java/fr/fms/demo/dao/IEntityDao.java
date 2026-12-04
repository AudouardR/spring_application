package fr.fms.demo.dao;

import java.util.List;

public interface IEntityDao<E,I> {
	public E save(E e);
	public E findOne(I id);
	public void update(E e);
	public void delete(E e);
	public List<E> findAll();
}
