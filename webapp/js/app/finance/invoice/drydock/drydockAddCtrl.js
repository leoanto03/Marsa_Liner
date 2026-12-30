/**
 * 
 */'use strict';

app.controller('drydockAddCtrl', function($scope,toaster,$filter, $state, $rootScope, $http, $location, logger, $log,
        ngDialog, utilsService,$injector,sharedProperties,validationService) {
   
    
    $scope.cancel = function() {
        $state.go('app.finance.invoice.drydock.list');
    };

    $scope.reset=function(){
        $scope.drydock=[];
       
    }
    $scope.dropdownData = function(){
    
        $http.get('app/commonUtility/getVesselList').success(function(datas) {
            $scope.vesselList = datas;
            }).error(function(datas) {
        });
   
     
    }
    $scope.dropdownData();
    $scope.isEdit = false;
    $scope.drydock = {
                vessel:'',
                size : '',
                monthlyreserve : '',
                daystodrydock : '',
                monthstodrydock : '',
                reserveforthismonth : '',
                builtyr : '',
                nextdueyr : '',
                bwtstobeinstalled : '',
                budget : 0.0,
                totalbudget : '',
                bwtsbudget : 0.0,
                scrapage :"true",
                nsnfinanced :"true",

        }
    $scope.bwtsList=[{
        id:'YES',
        text:'YES'
    },
    {
        id:'NO',
        text:'NO'
    }]
    
    $scope.calculateTotalAmount = function() {
        var approxbudget = 0.0;
      var  bwtsbudget = 0.0;
        approxbudget    = $scope.drydock.budget;
        bwtsbudget   = $scope.drydock.bwtsbudget;
        $scope.drydock.totalbudget = (parseFloat(bwtsbudget) + parseFloat(approxbudget) ).toFixed(2) ;

    };
    
    $scope.checkDatesCL = function(drydock) {
        var noOfDays = 0;
        var noOfmonths = 0;
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth()+1;

        var yyyy = today.getFullYear();
        var today = dd + '/' + mm + '/' + yyyy;
    noOfDays = moment(drydock.nextdueyr, 'DD/MM/YYYY').diff(moment(today, 'DD/MM/YYYY'), 'days');
    noOfmonths = moment(drydock.nextdueyr, 'DD/MM/YYYY').diff(moment(today, 'DD/MM/YYYY'), 'months');
        drydock.daystodrydock = noOfDays;
        drydock.monthstodrydock = noOfmonths;
    };
    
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
          
            
            var SaveData = $scope.drydock;
            console.log("Save Detail");
            console.log(SaveData);
            
            var myURL = 'app/drydock/add';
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
                  
         
                  
               logger.logSuccess(" Added Successfully");
                $scope.cancel();
                $location.path("/invoice/drydock/drydocklist");
              }
              else{
                  logger.logSuccess(" Added Successfully");
                  $location.path("/invoice/drydock/drydocklist");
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
            obj = $filter('filter')($scope.drydock.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            $scope.drydock.files.push({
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

        angular.forEach($scope.drydock.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.drydock.files = $scope.tempfilename;

    }
    
    
    
    
    
    
    
    
   
  /*  $scope.upload = function() {
        if ($scope.files.length > 0) {

                   angular.forEach($scope.files, function(files, index) {
                       var frmData = new FormData();
                       frmData.append("file", files);
                       frmData.append("journalvoucher");
                       $.ajax({
                           type : "POST",
                           url :  'app/drydock/uploadfile',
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
      var myURL = 'app/drydock/uploadfile';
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

app.controller('drydockEditCtrl', function($timeout,$scope,$state,$filter, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService) {
   

    var path = $location.path();
    var splitPath = path.split("/");
    var code = splitPath[splitPath.length - 1];
    $scope.drydock = {
            vessel:'',
            size : '',
            monthlyreserve : '',
            daystodrydock : '',
            monthstodrydock : '',
            reserveforthismonth : '',
            builtyr : '',
            nextdueyr : '',
            bwtstobeinstalled : '',
            budget : 0.0,
            totalbudget : '',
            bwtsbudget : 0.0,
            scrapage :"true",
            nsnfinanced :"true",

    }
    $scope.bwtsList=[{
        id:'YES',
        text:'YES'
    },
    {
        id:'NO',
        text:'NO'
    }]
    
    $scope.calculateTotalAmount = function() {
        var approxbudget = 0.0;
      var  bwtsbudget = 0.0;
        approxbudget    = $scope.drydock.budget;
        bwtsbudget   = $scope.drydock.bwtsbudget;
        $scope.drydock.totalbudget = (parseFloat(bwtsbudget) + parseFloat(approxbudget) ).toFixed(2) ;

    };
    
    $scope.checkDatesCL = function(drydock) {
        var noOfDays = 0;
        var noOfmonths = 0;
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth()+1;

        var yyyy = today.getFullYear();
        var today = dd + '/' + mm + '/' + yyyy;
    noOfDays = moment(drydock.nextdueyr, 'DD/MM/YYYY').diff(moment(today, 'DD/MM/YYYY'), 'days');
    noOfmonths = moment(drydock.nextdueyr, 'DD/MM/YYYY').diff(moment(today, 'DD/MM/YYYY'), 'months');
        drydock.daystodrydock = noOfDays;
        drydock.monthstodrydock = noOfmonths;
    };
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
            obj = $filter('filter')($scope.drydock.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            $scope.drydock.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                dbCode : ''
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
        angular.forEach($scope.drydock.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.drydock.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfilename;
        $scope.drydock.files = $scope.tempfilename;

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
        $state.go('app.finance.invoice.drydock.list');
    };

    $scope.isEdit = true;
  // $timeout(function() {
        var url = 'app/drydock/edit?code=' + code;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("EDIT data"); 
             
                $scope.drydock   =  data.dryDockBean;
               // $scope.drydock   =  data.drydockBean.remarks;


           

                $scope.drydock.isEdit = data.isEdit;                
            }
             
        });
 //  }, 1000);
       
  
      
    $scope.reset = function() {
        $scope.drydock=[];
        var url = 'app/drydock/edit?dbCode=' + dbCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("edit data");        
                console.log(data);
                $scope.drydock   =  data.drydockBean;
               
              //  $scope.tenderCalendar.isEdit = data.isEdit;                
            }
             
        });

    };
    $scope.update = function(TenderCalenderForm,tenderCalendar) {
     
    
        if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
        var updateData = $scope.drydock;
        console.log("update data")
        console.log(updateData)
        
     var myURL = 'app/drydock/update';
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
            $location.path("/invoice/drydock/drydocklist");
           // $scope.cancel();
            if(data.success==true){
                

                
                 if ($scope.files.length > 0) {

                     angular.forEach($scope.files, function(files, index) {
                         var frmData = new FormData();
                         frmData.append("file", files);
                         frmData.append("dbCode", data.dbCode);
                         $.ajax({
                             type : "POST",
                             url : "app/drydock/saveuploadfile",
                             data : frmData,
                             contentType : false,
                             processData : false,
                             success : function(result) {
                                
                                 logger.logSuccess(" Updated Successfully");
                                 $location.path("/pricing/drydock/drydocklist");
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
