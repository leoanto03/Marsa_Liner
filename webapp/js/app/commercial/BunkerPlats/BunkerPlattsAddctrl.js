/**
 * 
 */'use strict';

app.controller('BunkerPlattsAddctrl', function($scope,toaster,$filter, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,$injector,sharedProperties,validationService) {
   
 
    
    $scope.cancel = function() {
        $state.go('app.commercial.bunkerPlats.listNew');
    };

    $scope.reset=function(){
        $scope.databank=[];
       
    }


    $scope.isEdit = false;
    $scope.databank = {
            date:'',
            port : '',
            highsulphur : '',
            lowsulphur : '',
            mgsulphur : '',
            mgohighsulphur:'',
            sulphurmgo:'',
            mopssulphur:'',
            goppmsulphur:'',
            biofuel:'',
            biofuelUcome:'',
            biofuelFame:'',
            bunkerCode : '',
            debittables : [],
            select : ''
         

        }
    
    
    var today = new Date();
    var dd = today.getDate()-1;
    var mm = today.getMonth()+1; // January is 0!
    var yyyy = today.getFullYear();
    var HH = today.getHours();
    var MM = today.getMinutes();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    if (HH < 10) {
        HH = '0' + HH
    }
    if (MM < 10) {
        MM = '0' + MM
    }

    $scope.databank.date = dd + '/' + mm + '/'+ yyyy;
    
    $http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.mlomaster = datas.lQuotationBean;
    }).error(function(data) {

    });
    $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.sectorList = datas.commonUtilityBean;
    }).error(function(data) {

    });
    //$scope.getDropDownList();
    

    
    $scope.save = function(TenderCalenderForm,tenderCalendar) {
     
    
            if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
                
                var length = $scope.databank.debittables.length;
                var i = 0;
                for (i ; i < length; i++) {                                        
                $scope.databank.debittables[i].port=$scope.databank.port;
                
                }
                
                
                var SaveData = $scope.databank.debittables;
           // var SaveData = $scope.databank;           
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
                var date = data.date;
                debugger;
                if(data.success==true){
                  
        /*    if ($scope.files.length > 0) {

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

                 }*/
                  
               logger.logSuccess(" Added Successfully");
               $location.path("/bunkerPlatts/list");
               
              }else{
                  
                  logger.logError( date+"                   Already Exist!");
              }
            }).error(function(data) {
                logger.logSuccess("Unable to Save");
            });
        
        
        }else{
            
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
                       
        }
               
    };
    
    /*$scope.save = function(TenderCalenderForm,tenderCalendar) {
        
        
        if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
      
        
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
                logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
                   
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
    
   //add uplo;ad
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.databank.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            $scope.databank.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                dbCode : ''
            });

        }

    }
      
    
    
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.databank.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.databank.files = $scope.tempfilename;

    }
    
    
    
    
    
    
    
    
   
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
            sulphurmgo:'',
            mopssulphur:'',
            goppmsulphur:'',
            biofuel:'',
            biofuelUcome:'',
            biofuelFame:''
        };
        $scope.databank.debittables.push(drtable);
        
       /* $scope.row = {
                edit : false,
                amount : '', amountUSD : '', dtlNarration : ''
        };*/
    }
    
    
  //add Row
    $scope.addCredRow = function(debittables) {
      var len = debittables.length;
      var table = {
              select : '',
              slNo:1,
              date : '',
              //port : '',
              lowsulphur : '',
              highsulphur : '',
              mgsulphur : '',                           
              mgohighsulphur:'',
              sulphurmgo:'',
              mopssulphur:'',
              goppmsulphur:'',
              biofuel:'',
              biofuelUcome:'',
              biofuelFame:''
      };
      table.slNo = len+1;
      debittables.push(table);      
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
        $scope.databank.debittables = $scope.tablerow;
        
    };
    
    
    
    

});

app.controller('bunkerEditCtrl', function($timeout,$scope,$state,$filter, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService) {
    //CKEDITOR.loadFullCoreTimeout = 5;

    var path = $location.path();
    var splitPath = path.split("/");
    var bunkerCode = splitPath[splitPath.length - 1];

    $scope.databank = {
            date:'',
            port : '',
            highsulphur : '',
            lowsulphur : '',
            mgsulphur : '',
            mgohighsulphur:'',
            sulphurmgo:'',
            mopssulphur:'',
            goppmsulphur:'',
            biofuel:'',
            biofuelUcome:'',
            biofuelFame:'',
            bunkerCode : '',
            
         

        }
    
    $scope.getDropdownvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
            console.log(datas.portList);
            $scope.polList = datas.portList;
            $scope.podList = datas.portList;
        });

    }

    $scope.getDropdownvalue();
    
    $scope.cancel = function() {
        $state.go('app.commercial.bunkerPlats.listNew');
    };

    $scope.isEdit = true;
   
        var url = 'app/bunkerplats/edit?bunkerCode=' + bunkerCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("EDIT data"); 
             
                console.log(data);

                $scope.databank   =  data.bunkerPlatts;
         

              //  $scope.databank.isEdit = data.isEdit;                
            }
             
        });
  
       
  
      
    $scope.reset = function() {
        $scope.databank=[];
        var url = 'app/bunkerplats/edit?bunkerCode=' + bunkerCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("edit data");        
                console.log(data);
                $scope.databank   =  data.bunkerPlatts;
               
              //  $scope.tenderCalendar.isEdit = data.isEdit;                
            }
             
        });

    };
    $scope.update = function(TenderCalenderForm,tenderCalendar) {
  
    
        if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
        var updateData = $scope.databank;
        console.log("update data")
        console.log(updateData)
        
     var myURL = 'app/bunkerplats/update';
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
            logger.logSuccess(" Updated Successfully");
            $location.path("/bunkerPlatts/list");
           // $scope.cancel();
            if(data.success==true){/*
                

                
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
                                
                                 logger.logSuccess(" Updated Successfully");
                                 $location.path("/pricing/databank/databanklist");
                                 $scope.cancel();
                               
                             }
                         });
                     });

                 }
                 
               logger.logSuccess(" Updated Successfully");
               $scope.cancel();
             
                
            */}else{
                logger.logSuccess("Not Updated!");
            }
        }).error(function(data) {
            logger.logSuccess("Error!");
        });
        }
        
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
                       }

    };
});



app.controller('BunkerPlattsAddSpclPortctrl', function($scope,toaster,$filter, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,$injector,sharedProperties,validationService) {
      
    $scope.cancel = function() {
        $state.go('app.commercial.bunkerPlats.listNew');
    };

	$scope.reset = function() {
		$scope.databank = {
			date: '',
			port: '',
			highsulphur: '',
			lowsulphur: '',
			mgsulphur: '',
			mgohighsulphur: '',
			sulphurmgo: '',
			mopssulphur: '',
			goppmsulphur: '',
            biofuel:'',
            biofuelUcome:'',
            biofuelFame:'',
			bunkerCode: '',
			debittables: [],
			select: ''
		}
    }


    $scope.isEdit = false;
    $scope.databank = {
            date:'',
            port : '',
            highsulphur : '',
            lowsulphur : '',
            mgsulphur : '',
            mgohighsulphur:'',
            sulphurmgo:'',
            mopssulphur:'',
            goppmsulphur:'',
            biofuel:'',
            biofuelUcome:'',
            biofuelFame:'',
            bunkerCode : '',
            debittables : [],
            select : ''
        }
    
    var today = new Date();
    var dd = today.getDate()-1;
    var mm = today.getMonth()+1; // January is 0!
    var yyyy = today.getFullYear();
    var HH = today.getHours();
    var MM = today.getMinutes();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    if (HH < 10) {
        HH = '0' + HH
    }
    if (MM < 10) {
        MM = '0' + MM
    }

    $scope.databank.date = dd + '/' + mm + '/'+ yyyy;

	$scope.$watch('databank.port', function(newValue, oldValue) {
		if (newValue != null && newValue != undefined && newValue != '') {
			var url = 'app/bunkerplats/editSpecialCal?portCode=' + newValue;
			$http.get(url).success(function(data) {
				if (data.success == true) {
					$scope.databank.debittables = data.headerList;
				}
			});
		};
	});

	function formatDateToMMDDYYYY(inputDate) {
		const parts = inputDate.split('/');
		if (parts.length === 3) {
			const day = parts[0];
			const month = parts[1];
			const year = parts[2];

			return `${month}-${day}-${year}`;
		} else {
			return inputDate; // Return the input as-is if it doesn't match the expected format
		}
	}
	
	function doDateRangesOverlap(range1Start, range1End, range2Start, range2End) {
		return (range1Start <= range2End && range1End >= range2Start) ||
			(range2Start <= range1End && range2End >= range1Start);
	}

	$scope.saveSpclPort = function(TenderCalenderForm, tenderCalendar) {
		if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
			var length = $scope.databank.debittables.length;
			var i = 0;
			for (i; i < length; i++) {
				$scope.databank.debittables[i].port = $scope.databank.port;
			}
			$scope.rangesOverlap = false;
			for (var i = 0; i < length; i++) {
				const range1Start = new Date(formatDateToMMDDYYYY($scope.databank.debittables[i].fromdate));
				const range1End = new Date(formatDateToMMDDYYYY($scope.databank.debittables[i].toDate));
				for (var j = 0; j < length; j++) {
					if (i != j) {
						const range2Start = new Date(formatDateToMMDDYYYY($scope.databank.debittables[j].fromdate));
						const range2End = new Date(formatDateToMMDDYYYY($scope.databank.debittables[j].toDate));
						$scope.rangesOverlap = doDateRangesOverlap(range1Start, range1End, range2Start, range2End);
						if ($scope.rangesOverlap) {
							break;
						}
					}
				}
				if ($scope.rangesOverlap) {
					break;
				}
			}

			var SaveData = $scope.databank.debittables;
			if (!$scope.rangesOverlap) {
				var myURL = 'app/bunkerplats/addSpecialCal';
				$http({
					url: myURL,
					data: SaveData,
            	method : 'post',
					dataType: 'json',
					headers: {
						'Accept': 'application/json',
						'Content-Type': 'application/json'
					}
				}).success(function(data) {
					if (data.success == true) {
						logger.logSuccess(" Added Successfully");
						$location.path("/bunkerPlatts/list");
					} else {
						logger.logError("Already Exist!");
					}
				}).error(function(data) {
					logger.logSuccess("Unable to Save");
				});
			} else {
				logger.logError("Date overlapping. Please verify!");
			}
		} else {
			toaster.pop('error', "Please fill the required fields",
				logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
		}      
    };

    
    $scope.getDropdownvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
            $scope.polList = datas.portList;
        });

    }
    $scope.getDropdownvalue();
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;
    }
    
    $scope.loadDrTable = function() {
        var drtable = {};
        drtable ={
            select : '',
            slNo:1,
            fromdate : '',
            toDate : '',
            termDealT1 : '',
            termDealT2 : '',
            termDealJeddah : '',
            cochinDutyPaidValue : '',
            vizagDutyPaidValue : '',
            cochinDutyPaidPerc :''
        };
        $scope.databank.debittables.push(drtable);
    }
    
    
  //add Row
    $scope.addCredRow = function(debittables) {
      var len = debittables.length;
      var table = {
            select : '',
            slNo:1,
            fromdate : '',
            toDate : '',
            termDealT1 : '',
            termDealT2 : '',
            termDealJeddah : '',
            cochinDutyPaidValue : '',
            vizagDutyPaidValue : '',
            cochinDutyPaidPerc :''
      };
      table.slNo = len+1;
      debittables.push(table);      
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
        $scope.databank.debittables = $scope.tablerow;
        
    };
    
    
    
    

});
