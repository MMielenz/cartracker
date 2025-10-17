export default (sequelize, Sequelize) => {
  return sequelize.define(
    'FuelReceipt',
    {
      id: {
        type: Sequelize.UUID,
        defaultValue: Sequelize.UUIDV4,
        primaryKey: true,
        allowNull: false,
      },
      car: {
        type: Sequelize.STRING(120),
        allowNull: false,
      },
      date: {
        type: Sequelize.DATE,
        allowNull: false,
      },
      cost: {
        type: Sequelize.FLOAT,
        allowNull: false,
      },
      fuelAmount: {
        type: Sequelize.FLOAT,
        allowNull: false,
      },
      kilometerReading: {
        type: Sequelize.INTEGER,
        allowNull: false,
      },
      hasRefueledFully: {
        type: Sequelize.BOOLEAN,
        allowNull: false,
      },
    },
    {
      freezeTableName: true,
    }
  );
};
