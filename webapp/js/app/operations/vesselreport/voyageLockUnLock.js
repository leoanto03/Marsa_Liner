app.controller('lockAndUnLockCtrl', function($scope, $http, logger,$state) {

	$scope.rowCollection = [];

	$scope.getList = function() {
		$http.get('voyage/actualVoyage/getWPRApprovedVoyage').success(function(data) {
			if (data.success) {
				$scope.rowCollection = data.wprApprovedVoyageList;
			} else {
				logger.logError("Error in getting List..!");
			}
		}).error(function(data) {
			console.log("data" + data);
		});
	}

	$scope.getList();

	$scope.updateStatus = function(objBean, method) {

		var jsonData = {
			'wprid': objBean.wprid,
			'method': method
		}


		$http.post('voyage/actualVoyage/saveUnlockRemPendingWPR', jsonData).success(function(data) {
			if (data.success) {
				if (method === 'Lock') {
					logger.logSuccess("Locked Successfully!");
				} else {
					logger.logSuccess("Unlocked Successfully!");
				}
				$state.reload();
			} else {
				if (data.message) {
					logger.logError(data.message);
				} else {
					if (method === 'Lock') {
						logger.logError("Voyage is not Locked, Please check with Support..!");
					} else {
						logger.logError("Voyage is not Unlocked, Please check with Support..!");
					}
				}
			}
		}).error(function(data) {
			console.log("data" + data);
		});

	};

});