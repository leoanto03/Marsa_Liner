'use strict';
app.controller('oneoffinvrpCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$state) {
    
    $scope.voyagePL = {
        vesselId : '',
        vesselName : '',
        voyageNo : '',
        isEdit : false
    };
    
    $scope.getDropdownvalue = function() {

        
        //Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
    };
    
    $scope.$watch('voyagePL.vesselId', function(newValue, oldValue) {
        $scope.voyagePL.voyageNo = ''
        $scope.voyageList = [];
        if(newValue != ''){
            $scope.onChangeVessel($scope.voyagePL.vesselId);
        }
    });
    
  //Get Voyage dropDown
    $scope.onChangeVessel = function(vesselId) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
            $scope.voyageList = data;
            console.log( $scope.voyageList);
            $('#voyageNo').on('selectivity-selected',function(obj){
                $scope.voyagePL.voyageNo = obj.item.id;
            });
        });
    };  
    
    $scope.getDropdownvalue();    
    
    $scope.resetAll = function(){
        $('#vesselId').find('.fa-remove').click();
        $('#voyageNo').find('.fa-remove').click();
    }
    
    
    
    
    $scope.exportData = function(voyagePL) {
         console.log("data");
		console.log($scope.preliminary);
		if ( $scope.voyagePL.vesselId != '' && $scope.voyagePL.vesselId != null && $scope.voyagePL.vesselId != undefined) {
			if ($scope.voyagePL.voyageNo != '' && $scope.voyagePL.voyageNo != null && $scope.voyagePL.voyageNo != undefined ) {
			
		$http.post("app/oneoffinvreport/generateExcel", $scope.voyagePL).success(function(response) {

			if (response) {
				;
				$("#oneoffinverpt").bind('click', function() {
				});
				$('#oneoffinverpt').simulateClick('click');
				logger.logSuccess("Exported successfully!");
			} else {
				logger.logError("Failed to export");
			}

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
		} else {
				logger.logError("Please Select To  Date");
			}
			} else {
				logger.logError("Please Select From  Date");
			}
		
		$.fn.simulateClick = function() {
			return this.each(function() {
				if ('createEvent' in document) {
					var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
					evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
					this.dispatchEvent(evt);
				} else {
					this.click(); 
				}
			});
		}



	}
    
});


    
