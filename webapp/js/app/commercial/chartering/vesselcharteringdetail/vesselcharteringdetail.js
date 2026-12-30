'use strict'; 
app.controller('vesselCharterCyc', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller) {
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.rowCollectionlist = [];  
	$scope.isEdit =[];

	//** ********Add,Edit and Delete******** *//*
	$scope.add = function() {
		//$scope.isAdd = true;
		//$location.path("/commercial/vesselcharteringdetail/add");
		$state.go("app.commercial.vesselcharteringdetail.add");

	};

	$scope.editRow = function(charterid, index) {

        sharedProperties.setObject(charterid);			 
        $state.go("app.commercial.vesselcharteringdetail.Edit");
    };
		
		$scope.vesselchar = {
		vesselCode: '',
		fromdate: '',
		todate: '',
		charterty: ''
		};
	
$scope.reset = function() {
		$scope.vesselchar = {
			vesselCode: '',
		charterfromdate: '',
		chartertodate: '',
	 
		charterType: ''
		};
	}
	

	

	$scope.getlist = function() {

		$scope.rowCollectionlist = [];
		var url = 'app/vesselcharteringdetail/getlist';
		$http.post(url).success(function(data) {
			if (data.success == true) {
				$scope.rowCollectionlist = $scope.rowCollectionlist.concat(data.detailtab);

			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		$scope.offsetCount = $scope.offsetCount + $scope.limitCount;
	};
	$scope.getlist();

  
  
  

    /**
     * Delete Row
     */
    $scope.deleteRow = function(charterid, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/vesselcharteringdetail/delete?vesselCode=' + charterid;
            $http.get(myURL).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Vessel Request!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };

});



app.controller('vesselCharterCycAdd', function($scope,toaster,$filter, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,$injector,sharedProperties,validationService) {
   
 
    
    $scope.cancel = function() {
        $state.go('app.commercial.vesselcharteringdetail');
    };

    $scope.reset=function(){
        $scope.databank=[];
       
    }
    
    $scope.vesselList=[];


    $scope.isEdit = false;
    $scope.databank = {
            fromdate:'',
            todate: '',
           
           vesselCode :'' ,
            detailtab : [],
            
            charterty: '',
            select : '' 
         

        }
    
    
    
    $scope.getDropdownData=function(){
        //Get Vessel dropDown
        $http.get('bunkerRequest/vessel?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
    }
    $scope.getDropdownData();   
    

	$scope.save = function(Calenderfo) {

		if ($scope.databank.vesselCode != undefined && $scope.databank.vesselCode != '') {
			var alertmsg = "";

			angular.forEach($scope.databank.detailtab, function(row,index) {
				
				var ind = index + 1;
				
				if (row.fromdate == undefined || row.fromdate == '') {
					alertmsg += "<br> Row "+ind+" Please select From date ";
				}

				if (row.todate == undefined || row.todate == '') {
					alertmsg += "<br> Row "+ ind + " Please select To date " ;
				}
				
				if (row.charterty == undefined || row.charterty == '') {
					alertmsg +=" <br>Row"+ ind + " Please select Charter Type <br>"  ;
				}


			});

			if (alertmsg == "") {

				var SaveData = $scope.databank;
				// var SaveData = $scope.databank;           
				console.log("Save Detail");
				console.log(SaveData);

				var myURL = 'app/vesselcharteringdetail/add';
				$http({
					url: myURL,
					data: SaveData,
					method: 'post',
					dataType: 'json',
					headers: {
						'Accept': 'application/json',
						'Content-Type': 'application/json'
					}
				}).success(function(data) {

					if (data.success == true) {

						logger.logSuccess(" Added Successfully");
						$location.path("/commercial/vesselcharteringdetail");

					} else {

						logger.logError(" Already Exist!");
					}
				}).error(function(data) {
					logger.logSuccess("Unable to Save");
				});
			} else {
				logger.logError(alertmsg);
			}

		} else {
			logger.logError("Please Select Vessel Code!");
		}

	};
    
    /*$scope.save = function(Calenderfo,CalenderJo) {
        
        
        if (new validationService().checkFormValidity($scope.Calenderfo)) {
      
        
        var SaveData = $scope.databank;
        console.log("Save Detail");
        console.log(SaveData);
        
        var myURL = 'app/bunkerplats/add';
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
            debugger;
            if(data.success==true){
              
        if ($scope.files.length > 0) {

                  angular.forEach($scope.files, function(files, index) {
                      var frmData = new FormData();
                      frmData.append("file", files);
                      frmData.append("dbCode", data.dbCode);
                      $.ajax({
                          type : "POST",
                          url : "app/databank/saveuploadfile",
                          data : frmData,
                          contentType : false,
                          processData : false,
                          success : function(result) {
                              logger.logSuccess("Created successfully!");
                              $location.path("/pricing/databank/databanklist");
                          }
                      });
                  });

             }
              
           logger.logSuccess(" Added Successfully");
           $location.path("/bunkerPlatts/list");
           
          }
          else{
              logger.logError(" Already Exist!");
          }
        }).error(function(data) {
            logger.logSuccess("Unable to Save");
        });
    
    
    }else{
        
        toaster.pop('error', "Please fill the required fields", 
                logger.getErrorHtmlNew($scope.Calenderfo.$validationSummary), 555000, 'trustedHtml');
                   
    }
           
};*/

    
    $scope.getDropdownvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
            console.log(datas.portList);
            $scope.polList = datas.portList;
            $scope.podList = datas.portList;
        });

    }

    $scope.getDropdownvalue();
    
    

     
    
    
    
    
    
    
    
   
  /*  $scope.upload = function() {
        if ($scope.files.length > 0) {

                   angular.forEach($scope.files, function(files, index) {
                       var frmData = new FormData();
                       frmData.append("file", files);
                       frmData.append("journalvoucher");
                       $.ajax({
                           type : "POST",
                           url :  'app/databank/uploadfile',
                           data : frmData,
                           contentType : false,
                           processData : false,
                           success : function(result) {
                               logger.logSuccess("Upload successfully!");
                           }
                       
                       }); 
                   });
                  
               }
               else{
                   logger.logError("Please choose a file and click add(+) button")
               }
              
           
           }*/
           
    
    
    
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    
    
   /* $scope.deleteuploadfiles = function(journalVoucherId ,filename) {
//      alert(2);
      $scope.tempfiles = [];
      $scope.tempfilename = [];
      var myURL = 'app/databank/uploadfile';
      $http({
          url : myURL,
          data : journalVoucherId,
          method : 'post',
          dataType : 'json',
          headers : {
              'Accept' : 'application/json',
              'Content-Type' : 'application/json'
          }
      }).success(function(data) {
          if (data == true) {
              $scope.displayedCollection.splice(index, 1);
              logger.logSuccess("File Deleted Successfully");
          } else
              logger.logError("Cannot Delete Journal Voucher!");
      }).error(function(data) {
          logger.logSuccess("Cannot Delete Journal Voucher!");
      });
      angular.forEach($scope.files, function(value, index) {
          if (filename != value.name) {
              $scope.tempfiles.push(value);
          }

      });

      angular.forEach($scope.viewInvoiceHeader.files, function(value, index) {
          if (filename != value.filename) {
              $scope.tempfilename.push(value);
          }

      });
      $scope.files = $scope.tempfiles;
      $scope.viewInvoiceHeader.files = $scope.tempfilename;

  }
  */
    
    $scope.loadDrTable = function() {
        var drtable = {};

        drtable ={
            select : '',
            slNo:1,
            port : '',
            date : '',
            lowsulphur : '',
            highsulphur : '',
            mgsulphur : '',
            mgohighsulphur:'', 
            
            vesselCode: '',
		         fromdate: '',
		         todate: '',
		        charterty: '',
            sulphurmgo:'',
            mopssulphur:'',
            goppmsulphur:'',
        };
        $scope.databank.detailtab.push(drtable);
        
       /* $scope.row = {
                edit : false,
                amount : '', amountUSD : '', dtlNarration : ''
        };*/
    }
    
    
  //add Row
    $scope.addCredRow = function(detailtab) {
      var len = detailtab.length;
      var table = {
              select : '',
              slNo:1,
              date : '',
              //port : '',
            	vesselCode: '',
		         fromdate: '',
		         todate: '',
		        charterty: '',
              sulphurmgo:'',
              mopssulphur:'',
              goppmsulphur:'',
      };
      table.slNo = len+1;
      $scope.databank.detailtab.push(table);      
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
        $scope.databank.detailtab = $scope.tablerow;
        
    };
    
    $scope.reset = function(){
	
	/*$scope.databank.vesselCode='';
	$scope.databank.detailtab = []; 
	
	/*	$scope.databank.vesselCode
                $scope.databank.maxSPeed 
              	$scope.databank.minSPeed
                $scope.databank.vesselConsumptionDet
*/       $scope.databank.vesselCode = "" 
         $scope.databank.detailtab =[]  ;
        // var len = $scope.databank.detailtab.length; 
        // $scope.databank.detailtab = len+1;
         $scope.addCredRow($scope.databank.detailtab);
} 
    
	$scope.toDateCalculation = function(todate, index, row) {

		if (todate != null && todate != undefined && todate != '') {

			var from = row.fromdate;

			if (from == null || from == undefined || from == '') {
				logger.logError("Please Select the from date");
				row.todate = '';
			}

			else {
				var parts = String(from).split("/");
				var valfromdate = parts[2] + '-' + parts[1] + '-' + parts[0];
				var fromDate = new Date(valfromdate);

				var partsss = String(todate).split("/");
				var valtodate = partsss[2] + '-' + partsss[1] + '-' + partsss[0];
				var toDate = new Date(valtodate);

				if (fromDate > toDate) {
					logger.logError("Please Select To Date greater then From Date");
					row.todate = '';
				}

			}

		}
	}      
	
	
	
	$scope.fromDateCalculation = function(fromdate, index, row) {

		var to = row.todate;
		if (to != null || to != undefined || to != '') {

			if (fromdate != null && fromdate != undefined && fromdate != '') {

				var parts = String(fromdate).split("/");
				var valfromdate = parts[2] + '-' + parts[1] + '-' + parts[0];
				var fromDate = new Date(valfromdate);

				var partsss = String(to).split("/");
				var valtodate = partsss[2] + '-' + partsss[1] + '-' + partsss[0];
				var toDate = new Date(valtodate);

				if (fromDate > toDate) {
					logger.logError("Please Select From Date lesser then To Date");
					row.fromdate = '';
				}

			}

		}


	}
                
    
    
    

});



app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };   
    
  });  
 
app.controller('datetimectrl', function($scope,$http, $filter,logger,$timeout) {  
	

});

  
  
app.controller('vesselCharterCycEdit', function($timeout,$scope,$state,$filter, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService,sharedProperties) {
    //CKEDITOR.loadFullCoreTimeout = 5;

$scope.charterid =sharedProperties.getObject();  

    $scope.vesselList=[];
    $scope.databank = {
       vesselCode: '',
		fromdate: '',
		todate: '',
		charterty: '',
         detailtab : [],   
          select : ''  , 
         

        }   
        
         
    $scope.getDropdownData=function(){
        //Get Vessel dropDown
        $http.get('bunkerRequest/vessel?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
    }
    $scope.getDropdownData();     
    
    $scope.databank.detailtab = [{
      row : []
  }];
    
    
    $scope.addCredRow = function(detailtab) {
        var len = detailtab.length;
      var table = {
               
          vesselCode: '', 
            slNo:1,
		fromdate: '',
		todate: '',
		charterty: '',
         detailtab : [],   
          select : ''  , 
         
           };
        table.slNo = len+1
      detailtab.push(table);
      
  };   
  
  
  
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
        $scope.databank.detailtab = $scope.tablerow;
        
    };
        
        
  
    $scope.cancel = function() {
        $state.go('app.commercial.vesselcharteringdetail');
    };

    $scope.isEdit = true;
   
        var url = 'app/vesselcharteringdetail/edit?charterid=' + $scope.charterid;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("EDIT data"); 
             
                console.log(data);

                $scope.databank.detailtab   =  data.detailtab; 
                
                  $scope.databank.vesselCode =  data.detailtab[0].vesselCode;

              //  $scope.databank.isEdit = data.isEdit;                
            }
             
        });

  
       
  
      
    $scope.reset = function() {
        $scope.databank=[];
        var url = 'app/vesselcharteringdetail/edit?charterid=' + $scope.charterid;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("edit data");        
                console.log(data);
                $scope.databank.fromdate = data.fromdate;
              	$scope.databank.todate = data.todate;
                $scope.databank.charterty  =data.charterty;
                $scope.databank.detailtab  =data.detailtab;
                
            }
             
        });  

    };   
    
    
    $scope.toDateCalculation = function(todate, index, row) {

		if (todate != null && todate != undefined && todate != '') {

			var from = row.fromdate;

			if (from == null || from == undefined || from == '') {
				logger.logError("Please Select the from date");
				row.todate = '';
			}

			else {
				var parts = String(from).split("/");
				var valfromdate = parts[2] + '-' + parts[1] + '-' + parts[0];
				var fromDate = new Date(valfromdate);

				var partsss = String(todate).split("/");
				var valtodate = partsss[2] + '-' + partsss[1] + '-' + partsss[0];
				var toDate = new Date(valtodate);

				if (fromDate > toDate) {
					logger.logError("Please Select To Date greater then From Date");
					row.todate = '';
				}

			}

		}
	}      
	
	
	
	$scope.fromDateCalculation = function(fromdate, index, row) {

		var to = row.todate;
		if (to != null || to != undefined || to != '') {

			if (fromdate != null && fromdate != undefined && fromdate != '') {

				var parts = String(fromdate).split("/");
				var valfromdate = parts[2] + '-' + parts[1] + '-' + parts[0];
				var fromDate = new Date(valfromdate);

				var partsss = String(to).split("/");
				var valtodate = partsss[2] + '-' + partsss[1] + '-' + partsss[0];
				var toDate = new Date(valtodate);

				if (fromDate > toDate) {
					logger.logError("Please Select From Date lesser then To Date");
					row.fromdate = '';
				}

			}

		}


	}
    
	$scope.update = function(Calenderfo) {

		if ($scope.databank.vesselCode != undefined && $scope.databank.vesselCode != '') {
			var alertmsg = "";

			angular.forEach($scope.databank.detailtab, function(row, index) {

				var ind = index + 1;

				if (row.fromdate == undefined || row.fromdate == '') {
					alertmsg +=  "Row "+ind+" Please select From date ";
				}

				if (row.todate == undefined || row.todate == '') {
					alertmsg += "<br> Row "+ ind + " Please select To date ";
				}

				if (row.charterty == undefined || row.charterty == '') {
					alertmsg += " <br>Row"+ ind + " Please select Charter Type <br>";
				}


			});

			if (alertmsg == "") {


				var myURL = 'app/vesselcharteringdetail/update';
				$http({
					url: myURL,
					data: updateData,
					method: 'post',
					dataType: 'json',
					headers: {
						'Accept': 'application/json',
						'Content-Type': 'application/json'
					}
				}).success(function(data) {
					logger.logSuccess(" Updated Successfully");
					$location.path("/commercial/vesselcharteringdetail");
					// $scope.cancel();
					if (data.success == true) {


						logger.logSuccess(" Updated Successfully");
						$scope.cancel();

					} else {
						logger.logSuccess("Not Updated!");
					}
				}).error(function(data) {
					logger.logSuccess("Error!");
				});
			} else {
				logger.logError(alertmsg);
			}

		} else {
			logger.logError("Please Select Vessel Code!");
		}



	};





   }); 
   
