/**
 * 
 */'use strict';

app.controller('dataBankAddCtrl', function($scope,toaster,$filter, $timeout, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,$injector,sharedProperties,validationService) {
   
    CKEDITOR.loadFullCoreTimeout = 5;
    
    $scope.cancel = function() {
        $state.go('app.salesmarketing.pricing.databank.list');
    };

    $scope.reset=function(){
        $scope.databank=[];
       
    }

    $scope.isEdit = false;
    $scope.databank = {
            dbCode:'',
            service : '',
            customer : '',
            validFrom : '',
            validTo : '',
            agreementDetails : '',
            remarks:'',
            companyCode:'',
            files : []
          

        }
    
    
    
    $scope.companyList=[{
        id:' MARSALINER',
        text:'MARSALINER'
    },
    {
        id:'JV',
        text:'JV'
    }]
    
    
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
        var keys = Object.keys(CKEDITOR.instances);
        $scope.databank.remarks = CKEDITOR.instances[keys[0]].getData();
    
            if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
          
            
            var SaveData = $scope.databank;
            console.log("Save Detail");
            console.log(SaveData);
            
            var myURL = 'app/databank/add';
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
                if(data.success==false){
                  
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
                $scope.cancel();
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
               
    };
    
    
    
    
    
   //add upload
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
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.databank.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								dbCode: ''
							});
						}, 1000);
					}
				}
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
    
    
    
    
    
    

});

app.controller('dataBankEditCtrl', function($timeout,$scope,$state,$filter, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService) {
    //CKEDITOR.loadFullCoreTimeout = 5;

    var path = $location.path();
    var splitPath = path.split("/");
    var dbCode = splitPath[splitPath.length - 1];

    $scope.databank = {
            dbCode:'',
            service : '',
            customer : '',
            validFrom : '',
            validTo : '',
            agreementDetails : '',
            remarks :'',
            companyCode:'',
            files:[]
          

        }
    $http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.mlomaster = datas.lQuotationBean;
    }).error(function(data) {

    });
    $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.sectorList = datas.commonUtilityBean;
    }).error(function(data) {

    });
   
    //add upload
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
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.databank.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								dbCode: ''
							});
						}, 1000);
					}
				}
			});

		}

	}
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    
    
    
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.databank.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.databank.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfilename;
        $scope.databank.files = $scope.tempfilename;

    }
    
    $scope.downloadNewFile = function(id) {
        debugger;
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
    }
    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }
    
    
    
    
    
    
    
    
    
    
    
    
    $scope.cancel = function() {
        $state.go('app.salesmarketing.pricing.databank.list');
    };

    $scope.isEdit = true;
   $timeout(function() {
        var url = 'app/databank/edit?dbCode=' + dbCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("EDIT data"); 
                $scope.companyList=[{
                    id:' MARSALINER',
                    text:'MARSALINER'
                },
                {
                    id:'JV',
                    text:'JV'
                }]
                console.log(data);

                $scope.databank   =  data.dataBankBean;
               // $scope.databank   =  data.dataBankBean.remarks;


                $scope.databank.files = data.files;
               var keys = Object.keys(CKEDITOR.instances);
         //       $scope.databank  = CKEDITOR.instances[keys[0]].getData();
                
                $scope.databank.remarks=CKEDITOR.instances[keys[0]].setData(data.dataBankBean.remarks);



                $scope.databank.isEdit = data.isEdit;                
            }
             
        });
   }, 1000);
       
  
      
    $scope.reset = function() {
        $scope.databank=[];
        var url = 'app/databank/edit?dbCode=' + dbCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("edit data");        
                console.log(data);
                $scope.databank   =  data.dataBankBean;
               
              //  $scope.tenderCalendar.isEdit = data.isEdit;                
            }
             
        });

    };
    $scope.update = function(TenderCalenderForm,tenderCalendar) {
        var keys = Object.keys(CKEDITOR.instances);
        $scope.databank.remarks = CKEDITOR.instances[keys[0]].getData();
    
        if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
        var updateData = $scope.databank;
        console.log("update data")
        console.log(updateData)
        
     var myURL = 'app/databank/update';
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
            $location.path("/pricing/databank/databanklist");
           // $scope.cancel();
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
                                
                                 logger.logSuccess(" Updated Successfully");
                                 $location.path("/pricing/databank/databanklist");
                                 $scope.cancel();
                               
                             }
                         });
                     });

                 }
                 
               /*logger.logSuccess(" Updated Successfully");
               $scope.cancel();*/
             
                
            }else{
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
