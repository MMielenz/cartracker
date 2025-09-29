export default (sequelize, Sequelize) => {
  return sequelize.define(
    'User',
    {
      id: {
        type: Sequelize.INTEGER,
        primaryKey: true,
        autoIncrement: true,
      },
      email: {
        type: Sequelize.STRING(150),
        allowNull: false,
      },
      hashedPassword: {
        type: Sequelize.STRING(150),
        allowNull: false,
      },
    },
    {
      freezeTableName: true,
    }
  );
};
