'use strict';
app.controller('chartermissCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller) {
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.rowCollectionlist = [];

   //** ********Add,Edit and Delete******** *//*
	$scope.add = function() {
		$location.path("/reports/chartermissdetailadd");

	};
	$scope.editRow = function(charterarrivalid, index) {

        sharedProperties.setObject(charterarrivalid);
        $state.go("app.reports.chartermissdetailedit");
    };
	
	$scope.reset = function() {
		$scope.vesselchar = {
			vesselCode: '',
		charterfromdate: '',
		chartertodate: '',
		charteramount: ''
		};
	}
	
	$scope.vesselchar = {
		vesselCode: '',
		charterfromdate: '',
		chartertodate: '',
		charteramount: ''
		}
		
	$scope.getcharterdetaillist = function() {

		$scope.rowCollectionlist = [];
		var url = 'app/vesselcharter/getcharterdetaillist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.post(url).success(function(data) {
			if (data.success == true) {
				$scope.rowCollectionlist = $scope.rowCollectionlist.concat(data.vesselcharterbean);

				sharedProperties.setObject($scope.emptyObject);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		$scope.offsetCount = $scope.offsetCount + $scope.limitCount;
	};
	$scope.getcharterdetaillist();
	
	$scope.deleteRow = function(charterarrivalid, index) {
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/vesselcharter/deletedetail';
			$http({
				method: 'post',
				url: myURL,
				data: charterarrivalid,
			}).success(function(data) {
				if (data == true) {
					var tableData = $scope.rowCollection;
					$scope.rowCollection.splice(index, 1);
					logger.logSuccess("deleted successfully");
					$state.reload();
				} else {
					logger.logError("You Can't Delete this Record, Related Data Exist");
				}
			}).error(function(data) {

				logger.logSuccess("Error in Delete!");
			});
		});

	};
	
	
	
	
	});
app.controller('chartermissAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller) {
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.rowCollectionlist = [];

          $scope.vesselchar = {
			    vesselid: '',
		        sectorid: '',
		        effcapacity: '',
		        dailyhire: '',
		        revisehire: '',
		        noticedays: '',
		        charterPeriodMinType: '',
		        charterPeriodMinCount: '',
		        charterPeriodMaxType: '',
		        charterPeriodMaxCount: '',
		        ewriamount: ''
		        
		     };

    $scope.changeMin = function(type) {
        if (type == "D") {
            $scope.minValues = $scope.sDays;
        } else if (type == "M") {
            $scope.minValues = $scope.sMonths;
        }
    };

    
    
    $scope.changeMax = function(type) {
        if (type == "D") {
            $scope.maxValues = $scope.sDays;
        } else if (type == "M") {
            $scope.maxValues = $scope.sMonths;
        }
    };

     $scope.cancel = function() {
		$location.path("/reports/chartermissdetail");
	    };
	    
	    
	    $scope.getVesselApprovalObj = function() {
        $http.get('app/vesselcharter/getvesselapproval').success(function(result) {
	            $scope.sMonths = result.sMonths;
                $scope.sDays = result.sDays;
                $scope.periodTypes = result.periodTypes;
	           }).error(function(result) {
              })
	};
    $scope.getVesselApprovalObj();
	
     $scope.getDropdownList = function() {
     $http.get('app/commonUtility/getVesselList').success(function(datas) {
        $scope.vesselList = datas;
        })
     }
     $scope.getDropdownList();
     
     $scope.getSectorList = function() {
    $http.get('app/commonUtility/getSectorList').success(function(datas) {
        $scope.sectorList = datas;
        })
     }
     $scope.getSectorList();
     
     
      $scope.$watchCollection('[vesselchar.vesselid, vesselchar.sectorid]', function(newVal,oldVal) {

           
	

            if (newVal != '' && newVal != undefined ){
               
                
                $http.post('app/vesselcharter/loadList', $scope.vesselchar).success(function(datas) {
                    console.log(datas);
                        $scope.vesselchar.effcapacity = datas.charterdetail[0].vesselcapacity;
                        $scope.vesselchar.ewriamount = datas.charterdetail[0].ewriamount;
                        $scope.vesselchar.charteramount = datas.charterdetail[0].charteramount;
                        $scope.vesselchar.charfromdate = datas.charterdetail[0].charfromdate;
                        $scope.vesselchar.chartodate = datas.charterdetail[0].chartodate;
                        $scope.vesselchar.charterPeriodMaxCount = datas.charterdetail[0].charterPeriodMaxCount;
                        $scope.vesselchar.charterPeriodMinType = datas.charterdetail[0].charterPeriodMinType;
                        $scope.vesselchar.charterPeriodMinCount = datas.charterdetail[0].charterPeriodMinCount;
                        $scope.vesselchar.charterPeriodMaxType = datas.charterdetail[0].charterPeriodMaxType;
                        
                        
                }).error(function(data) {

                });
                 
            }
            
          
        });
    $scope.savefunction = function(vesselchar) {
        console.log("on save");
        console.log($scope.vesselchar);
     
        $http.post('app/vesselcharter/charterhiredetailsave', $scope.vesselchar).success(function(result) {
            if (result.success == true) {
	            logger.logSuccess(result.errormessage);
                $location.path("/reports/chartermissdetail");

            } else {
                if (result.errors != '') {
                    logger.logError(result.errors);
                } else {
                    logger.logError(result.errormessage);
                }

            }
        }).error(function(result) {

        });
    }
     
});app.controller('chartermissEditsCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller) {
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.rowCollectionlist = [];
      $scope.edit = true;
          $scope.vesselchar = {
			    vesselid: '',
		        sectorid: '',
		        effcapacity: '',
		        dailyhire: '',
		        revisehire: '',
		        noticedays: '',
		        charterid:'',
		        charterPeriodMinType: '',
		        charterPeriodMinCount: '',
		        charterPeriodMaxType: '',
		        charterPeriodMaxCount: '',
		        ewriamount: ''
		        
		     };

    $scope.changeMin = function(type) {
        if (type == "D") {
            $scope.minValues = $scope.sDays;
        } else if (type == "M") {
            $scope.minValues = $scope.sMonths;
        }
    };

    
    
    $scope.changeMax = function(type) {
        if (type == "D") {
            $scope.maxValues = $scope.sDays;
        } else if (type == "M") {
            $scope.maxValues = $scope.sMonths;
        }
    };

     $scope.cancel = function() {
		$location.path("/reports/chartermissdetail");
	    };
	    $scope.charterarrivalid = sharedProperties.getObject();
	    
	    $scope.getVesselApprovalObj = function() {
        $http.get('app/vesselcharter/getvesselapproval').success(function(result) {
	            $scope.sMonths = result.sMonths;
                $scope.sDays = result.sDays;
                $scope.periodTypes = result.periodTypes;
	           }).error(function(result) {
              })
	};
    $scope.getVesselApprovalObj();
	
     $scope.getDropdownList = function() {
     $http.get('app/commonUtility/getVesselList').success(function(datas) {
        $scope.vesselList = datas;
        })
     }
     $scope.getDropdownList();
     
     $scope.getSectorList = function() {
    $http.get('app/commonUtility/getSectorList').success(function(datas) {
        $scope.sectorList = datas;
        })
     }
     $scope.getSectorList();
     
     
      $scope.$watchCollection('[vesselchar.vesselid, vesselchar.sectorid]', function(newVal,oldVal) {

            
	

            if (newVal != '' && newVal != undefined ){
               
                
                $http.post('app/vesselcharter/loadList', $scope.vesselchar).success(function(datas) {
                    console.log(datas);
                        $scope.vesselchar.effcapacity = datas.charterdetail[0].vesselcapacity;
                        $scope.vesselchar.ewriamount = datas.charterdetail[0].ewriamount;
                        $scope.vesselchar.charteramount = datas.charterdetail[0].charteramount;
                        $scope.vesselchar.charterPeriodMaxCount = datas.charterdetail[0].charterPeriodMaxCount;
                        $scope.vesselchar.charterPeriodMinType = datas.charterdetail[0].charterPeriodMinType;
                        $scope.vesselchar.charterPeriodMinCount = datas.charterdetail[0].charterPeriodMinCount;
                        $scope.vesselchar.charterPeriodMaxType = datas.charterdetail[0].charterPeriodMaxType;
                        
                        
                }).error(function(data) {

                });
                 
            }
            
          
        });
        
        
        
        var charterid = $scope.charterarrivalid;
    if (charterid == undefined) {
        var vesselid = $scope.vesselchar.vesselid;
        var sectorid = $scope.vesselchar.sectorid;
        var effcapacity = $scope.vesselchar.effcapacity;
         var charteramount = $scope.vesselchar.charteramount;
        var revisehire = $scope.vesselchar.revisehire;
        var noticedays = $scope.vesselchar.noticedays;
        var ewriamount = $scope.vesselchar.ewriamount;

        $scope.vesselchar.edit = false;
    } else {
        $http.post('app/vesselcharter/editdetail', charterid).success(function(result) {

            if (result.edit == false) {
                logger.logError("Please Try Again");
            } else {

                console.log(result);
                $scope.vesselchar.vesselid = result.vesselid;
                $scope.vesselchar.sectorid = result.sectorid;
                $scope.vesselchar.effcapacity = result.effcapacity;
                $scope.vesselchar.charteramount = result.charteramount;
                $scope.vesselchar.revisehire = result.revisehire;
                $scope.vesselchar.noticedays = result.noticedays;
                $scope.vesselchar.ewriamount = result.ewriamount;
                $scope.vesselchar.charfromdate = result.charfromdate;
                $scope.vesselchar.chartodate = result.chartodate;
                $scope.vesselchar.charterPeriodMinType = result.charterPeriodMinType;
                $scope.vesselchar.charterPeriodMinCount = result.charterPeriodMinCount;
                $scope.vesselchar.charterPeriodMaxType = result.charterPeriodMaxType;
                $scope.vesselchar.charterPeriodMaxCount = result.charterPeriodMaxCount;
                $scope.vesselchar.charterarrivalid = result.charterarrivalid;
                $scope.vesselchar.edit = true;

            }

        }).error(function(data) {
            console.log("data" + data);
        });

    }
    $scope.update = function(vesselchar) {
        console.log("on save");
        console.log($scope.vesselchar);
        var charterid = $scope.charterarrivalid;
     $scope.vesselchar.charterid = $scope.charterarrivalid;
        $http.post('app/vesselcharter/updatedetail', $scope.vesselchar).success(function(result) {
            if (result.success == true) {
                logger.logSuccess("Saved successfully");
               $location.path("/reports/chartermissdetail");

            } else {
                if (result.errors != '') {
                    logger.logError(result.errors);
                } else {
                    logger.logError("Not Saved!");
                }

            }
        }).error(function(result) {

        });
    }
     
});
