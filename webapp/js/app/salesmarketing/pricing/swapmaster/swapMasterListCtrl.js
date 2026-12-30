/**
 * 
 */
'use strict';
app.controller('swapMasterListCtrl', function($scope, $rootScope, $http, sharedProperties, $stateParams, $location, logger, $log, ngDialog, $state, $modal, utilsService) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;

    $scope.getList = function() {
        var url = 'app/swapmaster/listSwap';
        $http.post(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.swapList);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getList();
    /** ********Add,Edit and Delete******** */


    $scope.add = function() {
        $state.go('app.finance.controlscreen.swap.swapmasteradd');
    };


    // remove to the real data holder
    $scope.deleteRow = function(swapId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/swapmaster/swapDelete';
            $http({
                url: myURL,
                data: swapId,
                method: 'post',
                dataType: 'json',
                headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                }
            }).success(function(data) {
                if (!data.success) {
                    logger.logError("Delete UnSuccessfull");
                } else {
                    logger.logSuccess(" Deleted Successfully");
                    //$state.go('app.finance.controlscreen.swap.swapmaster');
                    $state.reload();
                }
            }).error(function(data) {
                logger.logError("Error in Delete!");
            });
        }), function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        }

    };

    // Redirecting Page  

    $scope.EditRow = function(swapId) {
          $location.url('/swapmaster/edit?swapId=' + swapId);
    };
    
    $scope.ViewRow = function(swapId) {
          $location.url('/swapmaster/view?swapId=' + swapId);
    };
    
	$scope.viewDeclarationList = function() {
		$location.url('/swapdeclaration/list');
	}


});
