export default (sequelize, Sequelize) => {
  return sequelize.define(
    'Car',
    {
      id: {
        type: Sequelize.UUID,
        defaultValue: Sequelize.UUIDV4,
        primaryKey: true,
        allowNull: false,
      },
      name: {
        type: Sequelize.STRING(50),
        allowNull: false,
      },
      fuelType: {
        type: Sequelize.ENUM,
        values: ['PETROL', 'DIESEL'],
        allowNull: false,
      },
    },
    {
      freezeTableName: true,
    }
  );
};
