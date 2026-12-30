/**
 * 
 */'use strict';

app.controller('vesselConsumptionAddCtrl', function($scope,toaster,$filter, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,$injector,sharedProperties,validationService) {
   
 
    
    $scope.cancel = function() {
        $state.go('app.master.vessel.consumption');
    };

    $scope.reset=function(){
        $scope.databank=[];
       
    }
    
    $scope.isEdit = false;
    
$scope.vesselList = [];

    $scope.databank = {
           speed:'',
          meCons:'',
           vesselConsumptionDet : [],
         	 auxCons:'',
            select : '',
            vesselCode:'',
			maxSPeed:'',
			minSPeed:''
         

        }

    $scope.getDropdownData=function(){
        //Get Vessel dropDown
        $http.get('bunkerRequest/vessel?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
    }
    $scope.getDropdownData();
    
    
    $scope.save = function(VesselComsumptionForm,databank) {
     
if ($scope.databank.vesselCode != undefined && $scope.databank.vesselCode != '') {
			if ($scope.databank.minSPeed != undefined && $scope.databank.minSPeed != '') {
			if ($scope.databank.maxSPeed != undefined && $scope.databank.maxSPeed != '') {
			
			var alertmsg = "";

			angular.forEach($scope.databank.vesselConsumptionDet, function(row,index) {
				
				var ind = index + 1;
				
				if (row.speed == undefined || row.speed == '') {
					alertmsg += "<br> " + "Please select speed in Row " + ind;
				}

				if (row.meCons == undefined || row.meCons == '') {
					alertmsg += "<br> " + " Please select meCons in Row " + ind;
				}
				
				if (row.auxCons == undefined || row.auxCons == '') {
					alertmsg += "<br> " + " Please select auxCons in Row " + ind;
				}


			});

			if (alertmsg == "") {

				var SaveData = $scope.databank;
           // var SaveData = $scope.databank;           
            console.log("Save Detail");
            console.log(SaveData);
            
            var myURL = 'app/vesselConsumption/add';
            $http({
                url : myURL,
                data : SaveData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
				}).success(function(data) {

					if (data.success == true) {

						logger.logSuccess(" Added Successfully");
						$location.path("/vessel/vesselConsumption/list");

					} else {

						logger.logError(" Already Exist!");
					}
				}).error(function(data) {
					logger.logSuccess("Unable to Save");
				});
			} else {
				logger.logError(alertmsg);
			}
			}
			else {
			logger.logError("Please Select Max Speed!");
		}
		}
		else {
			logger.logError("Please Select Min Speed!");
		}

		} else {
			logger.logError("Please Select Vessel Code!");
		}
               
    };
    
    $scope.reset = function() {
			/*	$scope.databank.vesselCode
                $scope.databank.maxSPeed 
              	$scope.databank.minSPeed
                $scope.databank.vesselConsumptionDet
*/              location.reload()  
            }
 
	$scope.loadDrTable = function() {
		var drtable = {};

		drtable = {
			slNo: 1,
			speed: '',
			meCons: '',
			auxCons: '',
			select: '',
		};
		$scope.databank.vesselConsumptionDet.push(drtable);
	}


	//add Row
	$scope.addCredRow = function(vesselConsumptionDet) {
		var len = vesselConsumptionDet.length;
		var table = {
			slNo: '',
			speed: '',
			meCons: '',
			auxCons: '',
			select: '',
		};
		table.slNo = len + 1;
		vesselConsumptionDet.push(table);
	};

	$scope.loadDrTable();
       
    $scope.removeCredRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        angular.forEach($scope.tablerow,function(row,index){              
            row.slNo=index+1;             
         });
        $scope.databank.vesselConsumptionDet = $scope.tablerow;
        
    };
});

app.controller('vesselConsumptionEditCtrl', function($timeout,$scope,$state,$filter, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService,sharedProperties) {
    //CKEDITOR.loadFullCoreTimeout = 5;

    $scope.vesselCode = sharedProperties.getObject();

    $scope.databank = {
           speed:'',
          meCons:'',
           vesselConsumptionDet : [],
         	 auxCons:'',
            select : '',
            vesselCode:'',
			maxSPeed:'',
			minSPeed:''
        }
    
   $scope.vesselList = [];
    
   $scope.getDropdownData=function(){
        //Get Vessel dropDown
        $http.get('bunkerRequest/vessel?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
    }
    $scope.getDropdownData();
    
    $scope.cancel = function() {
        $state.go('app.master.vessel.consumption');
    };
//var vesselCode = $location.search().vesselCode;
   $scope.isEdit = true;
      $http.post('app/vesselConsumption/edit?vesselCode='+$scope.vesselCode).success(function(result) {

          if (result.success == false) {
              logger.logError("Please Try Again");
          } else {
             // $scope.databank = result.vesselConsumption;
              $scope.databank.vesselCode = result.vesselCode;
              $scope.databank.maxSPeed = result.maxSPeed;
              $scope.databank.minSPeed = result.minSPeed;
              $scope.databank.vesselConsumptionDet = result.vesselConsumptionDet;
             
          }
      }).error(function(data) {
          console.log("data" + data);
      });   
    
    $scope.reset = function() {
        $scope.databank=[];
        var url = 'app/vesselConsumption/edit?vesselCode=' + $scope.vesselCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("edit data");        
                console.log(data);
                $scope.databank.maxSPeed = data.maxSPeed;
              	$scope.databank.minSPeed = data.minSPeed;
                $scope.databank.vesselConsumptionDet   =  data.vesselConsumptionDet;
            }
             
        });

    };
    
$scope.update = function(VesselComsumptionForm,databank) {
	
     if ($scope.databank.vesselCode != undefined && $scope.databank.vesselCode != '') {
			if ($scope.databank.minSPeed != undefined && $scope.databank.minSPeed != '') {
			if ($scope.databank.maxSPeed != undefined && $scope.databank.maxSPeed != '') {
			
			var alertmsg = "";

			angular.forEach($scope.databank.vesselConsumptionDet, function(row,index) {
				
				var ind = index + 1;
				
				if (row.speed == undefined || row.speed == '') {
					alertmsg += "<br> " + "Please select speed in Row " + ind;
				}

				if (row.meCons == undefined || row.meCons == '') {
					alertmsg += "<br> " + " Please select meCons in Row " + ind;
				}
				
				if (row.auxCons == undefined || row.auxCons == '') {
					alertmsg += "<br> " + " Please select auxCons in Row " + ind;
				}


			});

			if (alertmsg == "") {

				 var updateData = $scope.databank;
      console.log("update data")
      console.log(updateData)
      
   var myURL = 'app/vesselConsumption/update';
      $http({
          url : myURL,
          data : updateData,
          method : 'post',
          dataType : 'json',
          headers : {
              'Accept' : 'application/json',
              'Content-Type' : 'application/json'
          }
				}).success(function(data) {
          $location.path("/vessel/vesselConsumption/list");
         // $scope.cancel();
          if(data.success==true){
                   logger.logSuccess(" Updated Successfully");  
          }else{
              logger.logSuccess("Not Updated!");
          }
      }).error(function(data) {
          logger.logSuccess("Error!");
      });
			} else {
				logger.logError(alertmsg);
			}
			}
			else {
			logger.logError("Please Select Max Speed!");
		}
		}
		else {
			logger.logError("Please Select Min Speed!");
		}

		} else {
			logger.logError("Please Select Vessel Code!");
		}
      

  };
  
 $scope.databank.vesselConsumptionDet = [{
      row : []
  }];
	$scope.loadDrTable = function() {
		var drtable = {};

		drtable = {
			slNo: 1,
			speed: '',
			meCons: '',
			auxCons: '',
			select: '',
		};
		$scope.databank.vesselConsumptionDet.push(drtable);
	}


	//add Row
	$scope.addCredRow = function(vesselConsumptionDet) {
		var len = vesselConsumptionDet.length;
		var table = {
			slNo: '',
			speed: '',
			meCons: '',
			auxCons: '',
			select: '',
		};
		table.slNo = len + 1;
		vesselConsumptionDet.push(table);
	};

	$scope.loadDrTable();
       
    $scope.removeCredRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        angular.forEach($scope.tablerow,function(row,index){              
            row.slNo=index+1;             
         });
        $scope.databank.vesselConsumptionDet = $scope.tablerow;
        
    };
  
});
