'use strict';

app.controller('journalVoucherCtrl', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $state, 
        $modal, utilsService,$controller,toaster,$timeout,$injector,sharedProperties) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=false;
    $scope.jvCode ='';
    $scope.jvcode='';
    $scope.activeList=[];
    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    if(window.localStorage.getItem('jv_list')==$scope.currentURL){
         //alert('window ' + $scope.currentURL + ' is already opened');
         //window.focus();
         //window.open($rootScope.currentURL,'_self').close();
         setTimeout(window.close(),5000);
         localStorage.removeItem('jv');
     }else{
         window.localStorage.setItem('jv', $scope.currentURL);
         localStorage.removeItem('jv');
     }
   

    $http.post('app/dashboard/getUserObj').success(function(datas) { 
    	console.log(datas);
        $scope.userDetails=datas;
        let userId = $scope.userDetails.userId;
        let username = $scope.userDetails.username;
        $scope.user = userId + '-' + username;
    }).error(function(datas) {
    });
    
    
    $scope.add = function() {
        $location.path('transaction/journalvoucher/add');
    };
    
    $scope.activeList = [ {
        id : 'true',
        text : 'Yes'
    }, {
        id : 'false',
        text : 'No'
    } ];
    
    
    
    
    $('#jvcode').selectivity({
        ajax : {
            url : 'app/journalVoucher/getjvcode',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    jvcode : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text
                };
            },
            results : function(data, offset) {
                console.log("journal")
                 console.log(data)
                return {
                  
                    results : data.lJournalVoucherBean,
                    more : (offset + data.lJournalVoucherBean.length > data.total_count)
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return (
                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'
                        );
            }
        }
    });
    
    $('#jvcode').on('selectivity-selected', function(obj) {
        $scope.jvcode = obj.id;
    });
    $('#jvcode').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.jvcode = '';
        }
    });
    
    
    
    $('#jvCode').selectivity({
        ajax : {
            url : 'app/journalVoucher/getJvCode',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    jvCode : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text
                };
            },
            results : function(data, offset) {
                console.log("journal")
                 console.log(data)
                return {
                  
                    results : data.lJournalVoucherBean,
                    more : (offset + data.lJournalVoucherBean.length > data.total_count)
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return (
                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'
                        );
            }
        }
    });
    
    $('#jvCode').on('selectivity-selected', function(obj) {
        $scope.jvCode = obj.id;
    });
    $('#jvCode').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.jvCode = '';
        }
    });
    
    $('#jvCode').selectivity({
        ajax : {
            url : 'app/journalVoucher/getJvCode',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    jvCode : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text
                };
            },
            results : function(data, offset) {
                console.log("journal")
                 console.log(data)
                return {
                  
                    results : data.lJournalVoucherBean,
                    more : (offset + data.lJournalVoucherBean.length > data.total_count)
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return (
                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'
                        );
            }
        }
    });
    
    $('#jvCode').on('selectivity-selected', function(obj) {
        $scope.jvCode = obj.id;
    });
    $('#jvCode').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.jvCode = '';
        }
    });
    $('#jvCode1').selectivity({
        ajax : {
            url : 'app/journalVoucher/getJvCode',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    jvCode : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text
                };
            },
            results : function(data, offset) {
                console.log("journal")
                 console.log(data)
                return {
                  
                    results : data.lJournalVoucherBean,
                    more : (offset + data.lJournalVoucherBean.length > data.total_count)
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return (
                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'
                        );
            }
        }
    });
    
    
    $('#jvCode1').on('selectivity-selected', function(obj) {
        $scope.jvCode = obj.id;
    });
    $('#jvCode1').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.jvCode = '';
        }
    });
    $('#jvCode2').selectivity({
        ajax : {
            url : 'app/journalVoucher/getJvCode',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    jvCode : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text
                };
            },
            results : function(data, offset) {
                console.log("journal")
                 console.log(data)
                return {
                  
                    results : data.lJournalVoucherBean,
                    more : (offset + data.lJournalVoucherBean.length > data.total_count)
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return (
                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'
                        );
            }
        }
    });
    
    
    $('#jvCode2').on('selectivity-selected', function(obj) {
        $scope.jvCode = obj.id;
    });
    $('#jvCode2').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.jvCode = '';
        }
    });
    
    
    $scope.jvsearch=function(){
        var code=$scope.jvCode 
        if(code==""){
         var code=$scope.jvcode       
        }
        var url = 'app/journalVoucher/getjvlist?formCode='+$('#form_code_id').val() + '&code=' +  code;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection =data.lJournalVoucherBeanDTO;
            }else{
                
                logger.logError("Error Please Try Again");

            }
        });
    }
    //new  
    $scope.bulk = function(jvCode1,jvCode2) {
        
     var   fromJournalNo =$("#jvCode1 .selectivity-single-select-input").val();
      var   toJournalNo =$("#jvCode2 .selectivity-single-select-input").val();

        var url = 'app/journalVoucher/bulkPrint?fromJournalNo=' + fromJournalNo+"&toJournalNo="+toJournalNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
    }
          
       //new 

    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        $scope.JVNumberList = [];
console.log("generation no")
console.log($('#form_code_id').val())
                $('#loading-bar-spinner').show();

        var url = 'app/journalVoucher/getlist?formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            if (data.success == true) {
                //forloop
                for(var i =0;i<data.lJournalVoucherBeanDTO.length;i++){
                    var dateSplitted = data.lJournalVoucherBeanDTO[i].dataOfIssue.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lJournalVoucherBeanDTO[i].voucherDate1=ms;
                 }
                debugger;
                $('#loading-bar-spinner').show();

                $scope.rowCollection = $scope.rowCollection.concat(data.lJournalVoucherBeanDTO);
                console.log("full list");
                console.log($scope.rowCollection);
//                angular.forEach(data.lJournalVoucherBeanDTO, function(value, key) {
//                    $scope.JVNumberList.push(value);
//                    
//                });
            }
        });
    };

    $scope.getTranslationList();
    $scope.getJVListAll = function() {
        var start = new Date().getTime(); 
        debugger;
        console.log("form code 1")
        console.log($('#form_code_id').val())
        var url = 'app/journalVoucher/getlistAll?formCode='+$('#form_code_id').val();

//        var url = 'app/cashbankreceipt/cbrAllList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
            debugger;
            console.log("data:::::::::::::::::JVListAll:::::::::::");
            $('#loading-bar-spinner').show();

            $scope.rowCollection = data.lJournalVoucherBeanDTOAll;
            console.log("full list");
            console.log($scope.rowCollection);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
       
    };
    /** ********Add,Edit and Delete******** */

    
    $scope.deleteRow = function(journalVoucherId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/journalVoucher/delete';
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
                    logger.logSuccess("Journal Voucher Deleted Successfully");
                } else
                    logger.logError("Error in Delete Journal Voucher!");
            }).error(function(data) {
                logger.logSuccess("Error in Delete Journal Voucher!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    $scope.journalVoucher = {
            jvDate : '',
            narration : '',
            company : '',
            companyCode : '',
            dataOfIssue : '',
            isEdit : false,
            tables : []
          
    }
    
    $scope.editedJournalVoucher = function(jvNumber, IndexVal) {
        $location.path("/transaction/journalvoucher/edit/"+jvNumber);
    }
    
    //journal start
    
    $scope.PendingJournalVoucher = function(jvNumber, IndexVal) {
        $location.path("/transaction/journalvoucher/Approvel/"+jvNumber);
    }
    
    //journal end

    
    $scope.copyJournalVoucher = function(jvNumber) {
        jvNumber=$("#jvCode .selectivity-single-select-input").val();
        console.log("jvNumber")
        console.log(jvNumber)
        if(jvNumber =="" || jvNumber ==undefined){
            logger.logError("Please select voucher");
        }else{
            $location.path('transaction/journalvoucher/copyJournalVoucher/' + jvNumber);    
        }
        
    }
    
    $scope.viewDraft = function(limit, offset) {
        console.log("hello")
        $state.go('app.finance.transaction.journalvoucher-draft');
    };
    
    $scope.PendingApprovalList = function(limit, offset) {
        console.log("hello")
        $state.go('app.finance.transaction.journalvoucher-pendingApprovalList');
    };
    
     $scope.closuremodulejv = function(limit, offset) {
        $state.go('app.finance.transaction.journalvoucher-closurejv');
    };
    
    $scope.view = function(jvNumber) {
        $location.path("/transaction/journalvoucher/view/"+jvNumber);
    }


    /*  $scope.reverseJV = function(){
          if($scope.jvcode =="" || $scope.jvcode ==undefined){
              logger.logError("Please select voucher");
          }else{
              debugger;
              $http.post('app/journalVoucher/reverseJV',$scope.jvcode).success(function(datas) {
                  if(datas.success == true){
                      logger.logSuccess(datas.sErrorMessage);
                  }else{
                      logger.logError(datas.sErrorMessage);
                  }
                  }).error(function(datas) {
              });
          }
      }*/
      
      $scope.reverseJV = function() {
          $scope.jvcode=$("#jvCode .selectivity-single-select-input").val();
          if($scope.jvcode =="" || $scope.jvcode ==undefined){
              logger.logError("Please select voucher");
          }else{
              ngDialog.open({
                  scope : $scope,
                  template : 'views/finance/transaction/transactionReverseDialog',
                  controller : $controller('JournalVoucherReverseCtrl', {
                      $scope : $scope,
                      sJvNumber: $scope.jvcode,
                      screenName: 'journalvoucher'
                  }),
                  className : 'ngdialog-theme-plain',
                  showClose : false,
                  closeByDocument : false,
                  closeByEscape : false,
                  preCloseCallback : $scope.getList
              });
          }
     };
     

     $scope.fileUpload = function () {
             ngDialog.open({
                 template : 'fileModal',
                 scope :$scope
             });
         
     }
     
     $rootScope.uploadPIFile = function(element){
         $scope.excelfile = element.files[0];
         console.log($scope.excelfile);
     }
     
     $rootScope.uploadPIStatement =function(){
    	 logger.clearNew();
         ngDialog.close();
         var excelfile=$scope.excelfile;
         if(excelfile==undefined){
            	 logger.logErrorNew("Supporting file is not uploaded through Bulk JV. Please upload in File!!"); 
         }  
         var fileExtension= excelfile.name;
         var fName=[];
         fName=fileExtension.split(".");
         console.log(fName);
         for(var i=0;i<fName.length;i++){
             if(fName[i] == "xls" || fName[i] == "xlsx" || fName[i] == "XLS"|| fName[i] == "XLSX"){
                 var frmData=new FormData();
                 $('.LoadingIndicator').show();

                 frmData.append("file",excelfile);
                 $.ajax({
                     type : "POST",
                     url : "app/journalVoucher/bulkUpload",
                     data : frmData,
                     contentType: false,
                     processData: false,
                     success : function(result) {
                         console.log(result);
                         $('.LoadingIndicator').hide();

                         if(result.success){
                             logger.logSuccess("Journal voucher uploaded and draft sucessfully");
                             logger.logError("Supporting file is not uploaded through Bulk JV. Please upload in JV View Screen!!");
                             $scope.getTranslationList();
                         }else{
                            
                 /*            toaster.pop('error', "", 
                                     result.message, 100000000, 'trustedHtml');*/
                             
                             logger.logErrorNew(result.message);
                         }                      
                     }
                    
                 });
             }else{
            	 logger.logErrorNew("Supporting file is not uploaded through Bulk JV. Please upload in File!!"); 
             }
             
         }
     }
     
     
    
     $scope.downloadZip = function(salesRpt) {
         console.log("Check 0 ");
         $http.post('app/cashbankreceipt/exportToExcel',salesRpt).success(function(data) {
             if (data) {
                 $scope.fileName = data.fileName + '.zip';
                 $scope.fileName1 = "/MARSALINER/quotationfilePath/"+data.fileName + '.zip';
                 $timeout(function() {
                     $("#RPTExport").bind('click', function() {
                     });
                     $('#RPTExport').simulateClick('click');
                 }, 200);

                 logger.logSuccess("Exported successfully!");


             } else {
                 logger.logSuccess("Failed to export");
             }

         }).error(function(data) {
             logger.logError("Error Please Try Again");
         });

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
     
     $scope.recurringJV = function(jvNumber) {
 	    jvNumber = $("#jvCode .selectivity-single-select-input").val();

 	    console.log("jvNumber");
 	    console.log(jvNumber);

 	    if (jvNumber === "" || jvNumber === undefined) {
 	        logger.logError("Please select voucher");
 	    } else {
 	        $rootScope.journalVoucherId = jvNumber;

 	        ngDialog.open({
 	            scope: $scope,
 	            template: 'views/finance/transaction/journalVoucherRecurrPopUp',
 	            controller: $controller('recurringJVCntrl', {
 	                $scope: $scope,
 	                $http: $http,
 	                ngDialog: ngDialog,
 	                logger: logger,
 	                $injector: $injector,
 	                sharedProperties: sharedProperties,
 	                toaster: toaster,
 	                $rootScope: $rootScope
 	            }),
 	            className: 'ngdialog-theme-plain',
 	            showClose: false,
 	            closeByDocument: false,
 	            closeByEscape: false,
 	            preCloseCallback: $scope.getList
 	        });
 	    }
 	};
});

//draft

app.controller('journalVoucherDraftCtrl', function( $state,$scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, 
        $modal, utilsService,$controller) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=false;
    $scope.jvcode ='';

    $scope.add = function() {
        $location.path('transaction/journalvoucher/add');
    };

    $scope.backToList = function() {
        $state.go('app.finance.transaction.journalvoucher.list');
    };

    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        $scope.JVNumberList = [];
        debugger;
        var url = 'app/journalVoucher/getDraftlist?formCode='+'F0015';
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lJournalVoucherBeanDTO);
                console.log("draft list")
                console.log($scope.rowCollection);
                angular.forEach(data.lJournalVoucherBeanDTO, function(value, key) {
                    $scope.JVNumberList.push(value);
                });
            }
        });
    };

    $scope.getTranslationList();
    /** ********Add,Edit and Delete******** */

    
    $scope.deleteRow = function(journalVoucherId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/journalVoucher/deleteJournalVoucher';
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
                    logger.logSuccess("Journal Voucher Deleted Successfully");
                } else
                    logger.logError("Error in Delete Journal Voucher!");
            }).error(function(data) {
                logger.logSuccess("Error in Delete Journal Voucher!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    $scope.journalVoucher = {
            jvDate : '',
            narration : '',
            company : '',
            companyCode : '',
            dataOfIssue : '',
            isEdit : false,
            tables : []
          
    }
    
    $scope.editedJournalVoucher = function(jvNumber, IndexVal) {
        $location.path("/transaction/journalvoucher/editTemp/"+jvNumber);
    }
    
    $scope.view = function(jvNumber) {
        $location.path("/transaction/journalvoucher/view/"+jvNumber);
    }

});
//draft

// jouncher start

app.controller('journalVoucherPendingApprovalCtrl', function( $state,$scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, 
        $modal, utilsService,$controller,$timeout,$filter) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=false;
    $scope.jvcode ='';
    
    $http.get('app/usermaster/getCompanyList?formCode=F0015').success(function(datas) {
        $scope.companyList = datas;
        var foundItemDest = $filter('filter')($scope.companyList, {
            baseCompany : 1
        })[0];
        $scope.pendingAcctData.companyCode = "C0001";
        if ($scope.pendingAcctData.companyCode != "") {
            $scope.getJVListUtil($scope.pendingAcctData.companyCode);
        }
    }).error(function(datas) {
    });

    $scope.add = function() {
        $location.path('transaction/journalvoucher/add');
    };

    $scope.backToList = function() {
        $state.go('app.finance.transaction.journalvoucher.list');
    };

    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        $scope.JVNumberList = [];
        debugger;
        var url = 'app/journalVoucher/getPendingApprovalList?formCode='+'F0015';
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lJournalVoucherBeanDTO);
                console.log("PendingApprovalList")
                console.log($scope.rowCollection);
                angular.forEach(data.lJournalVoucherBeanDTO, function(value, key) {
                    $scope.JVNumberList.push(value);
                });
            }
        });
    };

    $scope.getTranslationList();
    
    
    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas; 
        let userId = $scope.userDetails.userId;
        let username = $scope.userDetails.username;
        $scope.user = userId + '-' + username;
    }).error(function(datas) {
    });
    
    $scope.getJVListUtil = function() {
        $scope.rowCollection = [];
        $scope.totalPendingBCAmount = 0.0;
        var start = new Date().getTime();
        if ($scope.pendingAcctData.companyCode != "") {
            var url = 'app/journalVoucher/getPendingApprovalListNew?formCode='+'F0015'+'&companyCode=' + $scope.pendingAcctData.companyCode;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    $scope.rowCollection = $scope.rowCollection.concat(data.lJournalVoucherBeanDTO);
                    console.log("PendingApprovalList")
                    console.log($scope.rowCollection);
                    angular.forEach(data.lJournalVoucherBeanDTO, function(value, key) {
                        $scope.JVNumberList.push(value);
                    });
                }
                var end = new Date().getTime();
                var time = end - start;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            logger.logError("Please select company code");
        }

    };
    var draftdate;
    /** ********Add,Edit and Delete******** */
    //Approve start
    $scope.onSubmitpopup = function(displayedCollection) {
        ngDialog.close();
        ngDialog.open({
            template : 'PurchaseapprovalPendingListPg',
            scope : $scope,
            rootScope :$rootScope,
            displayedCollection: displayedCollection
        });
        
        
        $scope.getCurrentDate = function(){
            var today = new Date();
            var dd = today.getDate();
            var mm = today.getMonth() + 1;

            var yyyy = today.getFullYear();
            if (dd < 10) { dd = '0' + dd }
            if (mm < 10) { mm = '0' + mm }
            var today = dd + '/' + mm + '/' + yyyy;
            //$scope.journalVoucher.approveDate  = today;
        }
            $scope.getCurrentDate();
            
            $timeout(function() {
                $('#approveDate').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false
                });
            }, 500);
            $rootScope.displayedCollection=displayedCollection;
            console.log("FINAL"+$rootScope.displayedCollection);
            $rootScope.approvedate = $scope.journalVoucher.approveDate;
            
    };
    $scope.usercheck=false;
    var jvdate;
    var invdate,approvadate,check1,oldcheck,oldalert;
    
    $scope.selectOne = function(position, displayedCollection) {
        angular.forEach(displayedCollection, function(row, index) {
            if (position != index) {
                row.isSelected = false;
            } else {
                row.isSelected = true;
                if($scope.userDetails.username==row.createdName && row.closermodule=='N'){
                    $scope.usercheck=true;
                    draftdate=row.dataOfIssue;
                    $scope.journalVoucher.jvDate=draftdate;
                }else{
                	$scope.usercheck=false;
                	 jvdate=row.dataOfIssue;
                	 $scope.journalVoucher.jvDate=jvdate;
                     var year = (new Date).getFullYear();
                     approvadate=jvdate
                     var resd =jvdate;
                     var res =jvdate.split("/");
                     var apr=jvdate.split("/");
                     
                     if(year<apr[2]){
                        
                        // logger.logError("System will not allow to post future year of entry"+'\n'+approvadate+". Please select current year's date.");
                         oldalert="System will not allow to post future year of entry"+'\n'+approvadate+". Please select current year's date.";
                         oldcheck=true
                     } else {
                         $http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + jvdate).success(function(datas) {
                             if (datas) {
                                 //logger.logError("Account closed for year " + apr[2]);
         
                                 oldalert="Accounting period is closed. The draft JV date is " + jvdate;
                                 oldcheck=true
                             }
                         })
                     }
                }
            }
        });
    }
   
    $scope.fileUpload = function (voucher) {
        $scope.voucherNo = voucher;

        ngDialog.open({
            template: 'fileModal',
            scope: $scope
        });
    };

    $scope.close = function () {
        $scope.files = [];
        $scope.journalVoucher.files = [];
        ngDialog.close();
    };

    $rootScope.uploadFile = function (element) {
        const maxSizeBytes = 12 * 1024 * 1024;

        if (element.files[0].size > maxSizeBytes) {
            logger.logError("File size exceeds 12MB. Please upload a smaller file.");
            return;
        }

        $scope.excelfile = element.files[0];

        $timeout(function () {
            $scope.journalVoucher.addblock = false;
        }, 300);
    };

    $scope.checkundefined = function (value) {
        return (
            value == undefined ||
            value == 'undefined' ||
            value == null ||
            value == 'null' ||
            value == ''
        );
    };

    $scope.deleteuploadfiles = function (filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];

        angular.forEach($scope.files, function (row) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }
        });

        angular.forEach($scope.journalVoucher.files, function (row) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }
        });

        $timeout(function () {
            $scope.journalVoucher.addblock = false;
        }, 100);

        $scope.files = $scope.tempfiles;
        $scope.journalVoucher.files = $scope.tempfilename;
    };

    $scope.files = [];

    $scope.adduploadfiles = function () {

        $scope.journalVoucher.addblock = true;

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
            return;
        }

        if ($scope.journalVoucher.files == null) {
            $scope.journalVoucher.files = [];
        }

        var obj = $filter('filter')($scope.journalVoucher.files, {
            filename: $scope.excelfile.name
        }, true);

        // Validate extension
        var fileExt = $scope.excelfile.name.split('.').pop();
        var allowedExt = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';

        if (!allowedExt.includes(fileExt)) {
            logger.logError(
                "Please upload correct file extension. File name -\n'" +
                $scope.excelfile.name + "'"
            );

            $scope.objCBReceipt.files = [];
            $scope.excelfile = '';
            return;
        }

        if (obj && obj.length > 0) {
            logger.logError($scope.excelfile.name + " already added");
            return;
        }

        // Upload validation
        var frmData = new FormData();
        frmData.append("file", $scope.excelfile);

        $.ajax({
            type: "POST",
            url: "app/commonUtility/validateFile",
            data: frmData,
            contentType: false,
            processData: false,

            success: function (result) {
                if (!result.success) {
                    logger.logError(result.message);
                } else {
                    $timeout(function () {
                        $scope.files.push($scope.excelfile);

                        if ($scope.journalVoucher.files == undefined) {
                            $scope.journalVoucher.files = [];
                        }

                        $scope.journalVoucher.files.push({
                            filename: $scope.excelfile.name,
                            filepath: '',
                            invoiceno: ''
                        });
                    }, 1000);
                }
            }
        });

        $timeout(function () {
            $scope.journalVoucher.addblock = false;
        }, 300);
    };

    $scope.deleteRow = function (journalVoucherId, index) {
        ngDialog.openConfirm().then(function () {

            var myURL = 'app/journalVoucher/deleteJournalVoucher';

            $http({
                url: myURL,
                data: journalVoucherId,
                method: 'post',
                dataType: 'json',
                headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                }
            })
                .success(function (data) {
                    if (data == true) {
                        $scope.displayedCollection.splice(index, 1);
                        logger.logSuccess("Journal Voucher Deleted Successfully");
                    } else {
                        logger.logError("Error in Delete Journal Voucher!");
                    }
                })
                .error(function () {
                    logger.logError("Error in Delete Journal Voucher!");
                });

        }, function (reason) {
            console.log('Modal rejected. Reason: ', reason);
        });
    };

    $scope.upload = function () {

        if ($scope.files.length === 0) {
            logger.logError("Please choose a file and click add(+) button");
            return;
        }

        var totalFiles = $scope.files.length;
        var uploadedCount = 0;

        angular.forEach($scope.files, function (file) {

            var frmData = new FormData();
            frmData.append("file", file);
            frmData.append("quotation", $scope.voucherNo);

            $.ajax({
                type: "POST",
                url: "app/Quotation/saveuploadfile",
                data: frmData,
                contentType: false,
                processData: false,

                success: function () {
                    uploadedCount++;

                    if (uploadedCount === totalFiles) {
                        logger.logSuccess("All files uploaded successfully!");

                        $scope.getTranslationList();

                        $scope.$apply(function () {
                            ngDialog.close();
                        });
                    }
                },

                error: function () {
                    logger.logError("Error while uploading: " + file.name);
                }
            });

        });
    };

    
    $scope.$watch('journalVoucher.jvDate', function(value, oldValue) {
        $scope.selectedrow = [];
        var invdate,approvadate,check1;
        angular.forEach($rootScope.displayedCollection, function(row, index) {
            var check = row.isSelected;
            if (check == true) {
              //  invdate=row.dataOfIssue;
                check1 = row.isSelected;
                // alert("hiiiiii");
                delete row['select'];
                $scope.selectedrow.push(row);
               
            } else {

            }
           // break;
        });
        
       
        var year = (new Date).getFullYear();
        approvadate=$scope.journalVoucher.jvDate

        var apr=approvadate.split("/");
        
        if(year<apr[2]){
           
            logger.logError("System will not allow to post future year of entry"+'\n'+approvadate+". Please select current year's date.");
            $scope.journalVoucher.jvDate=''; 
		} else {
			$http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + value).success(function(datas) {
				if (datas) {
					logger.logError("Account closed for year " + apr[2]);
					$scope.journalVoucher.jvDate = '';
				}
			})
		}
	});
     $scope.pendingApproveOK = function() {
        $scope.selectedrow = [];
        var fileUploadCheck = false;
        debugger;
        angular.forEach($rootScope.displayedCollection, function(row, index) {
            var check = row.isSelected;
            if (check == true) {
                // alert("hiiiiii");
                delete row['isSelected'];
                $scope.selectedrow.push(row);
            } else {

            }
        });
        if($scope.journalVoucher.jvDate!=undefined){
        if(!oldcheck){
        if ($scope.selectedrow.length > 0) {
            $scope.isValidateSucess = true;
            // $scope.validateDataforApproveRecord($scope.selectedrow);
            debugger;

            if ($scope.isValidateSucess) {
                
                $http.get('app/journalVoucher/fileUploadCheck?jvNumber=' + $scope.selectedrow[0].jvDraftNumber).success(function(result) {

                   if (result.success == true) {
                        
                        var purchaseInvCodes = "";
                        $scope.lPurchaseInvoiceBean = $scope.selectedrow;
                        // $scope.purchaseInvoiceData = $scope.lPurchaseInvoiceBean;
                        debugger;
                        for (var iRowCtr = 0; iRowCtr < $scope.lPurchaseInvoiceBean.length; iRowCtr++) {
                            // if
                            // ($scope.lPurchaseInvoiceBean[iRowCtr].approveStatus
                            // != "Y") {
                            if (purchaseInvCodes == "") {
                                purchaseInvCodes = $scope.lPurchaseInvoiceBean[iRowCtr].jvDraftNumber; // creditNoteCode
                            } else {
                                purchaseInvCodes += "," + $scope.lPurchaseInvoiceBean[iRowCtr].jvDraftNumber;// creditNoteCode
                            }
                            // }
                        }
                        console.log("$scope.lCreditNoteBean::::::::::::creditnoteCodes:::::::::::::");
                        // alert($scope.purchaseInvoiceData.approveDate);
                        if($scope.journalVoucher.jvDate != undefined && $scope.journalVoucher.jvDate != ''){
                        if (purchaseInvCodes != "") {
                            $http.get('app/journalVoucher/approveJV?jvNumber=' + purchaseInvCodes + '&approveDate=' + $scope.journalVoucher.jvDate).success(function(result) {
                                console.log("data" + result);
                                if (result.success) {
                                    logger.logSuccess("Approve Record Successfully!");
                                    ngDialog.close();
                                    $scope.getTranslationList();
                                    // $scope.getCreditNoteListUtil();
                                } else {
                                    logger.logError(result.message);
                                    ngDialog.close();
                                    // $location.path("/transaction/creditnotehdr/pendingApprovalList");
                                    $scope.getTranslationList();
                                }
                            }).error(function(data) {
                                console.log("data" + data);
                            });
                        } else {
                            logger.logError("Record is Already Approved...");
                        }
						} else {
							logger.logError("Please Select Approve Date....");
						}
                       
                   } else {
                        logger.logError("The Supporting file is not uploaded.");
                        ngDialog.close();
                        $scope.getTranslationList();
                    }

                }).error(function(data){
                    
                });

             } else {
                logger.logError("Some of the selected row(s) not entered properly...");
            }

        } else {
            logger.logError("Please Select Atleast one row!...");
        }
        }else{
            logger.logError(oldalert);
        }
     }else{
    	 logger.logError("Please select the approve date to proceed...");
     }

    }
    
    // approve End
    
    $scope.validateDataforApproveRecord = function(selectedrow) {
        angular.forEach(selectedrow, function(row, index) {
            $scope.isBreak = true;
            if ($scope.isBreak) {
                if (row.purchaseDraftNo != "" && row.purchaseDraftNo != null) {
                    $scope.isValidateSucess = true;
                } else {
                    $scope.isValidateSucess = false;
                    $scope.isBreak = false;
                }
            }
        });
    }
    $scope.closeDialogOK = function() {
        $scope.getTranslationList();
        ngDialog.close();
    }
    
    $scope.deleteRow = function(journalVoucherId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/journalVoucher/deleteJournalVoucher';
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
                    logger.logSuccess("Journal Voucher Deleted Successfully");
                } else
                    logger.logError("Error in Delete Journal Voucher!");
            }).error(function(data) {
                logger.logSuccess("Error in Delete Journal Voucher!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    $scope.journalVoucher = {
            jvDate : '',
            narration : '',
            company : '',
            companyCode : '',
            dataOfIssue : '',
            isEdit : false,
            tables : []
          
    }
    
    $scope.editedJournalVoucher = function(jvNumber, IndexVal) {
        $location.path("/transaction/journalvoucher/editTemp/"+jvNumber);
    }
    
    $scope.PendingJournalVoucher = function(jvNumber, IndexVal) {
        $location.path("/transaction/journalvoucher/Approvel/"+jvNumber);
    }
    $scope.view = function(jvNumber) {
        $location.path("/transaction/journalvoucher/view/"+jvNumber);
    }

});

//jouncher end

app.controller('JournalVoucherReverseCtrl', function($scope, $http,ngDialog,logger,$location,sJvNumber,screenName,$timeout,$controller, $state) {
    $scope.jvReverseObj = {dataOfIssue:'', jvNumber:'',narration:''};
    
    $scope.screenNames = screenName;
    
        /*$timeout(function() {
            $("#jvReverse_Date").datetimepicker({
                minDate: "01/01/2016",
                format : 'DD/MM/YYYY',
                pickTime: false
            });
         }, 1000);
        
        $("#jvReverse_Date").on("dp.change", function(e) {
            $scope.jvReverseObj.dataOfIssue = $('#txtJvReverseDate').val();
        });*/
        
        $timeout(function() {
            $("#txtJvReverseDate").datetimepicker({
                minDate: "01/01/2016",
                format : 'DD/MM/YYYY',
                pickTime: false
            });
         }, 1000);
        
        $("#txtJvReverseDate").on("dp.change", function(e) {
            $scope.jvReverseObj.dataOfIssue = $('#txtJvReverseDate').val();
        });
    
        
    
    $scope.getCurrentDate = function(){
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) { dd = '0' + dd }
        if (mm < 10) { mm = '0' + mm }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.jvReverseObj.dataOfIssue  = today;
    }
        $scope.getCurrentDate();
    $scope.jvReverseObj.jvNumber = sJvNumber;
    
    $scope.$watch('jvReverseObj.dataOfIssue', function(value, oldValue) {
        if (value != '' && value != undefined) {
            var res = value.split("/");
            $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                if(datas){
                    logger.logError("Account closed for year "+ res[2]);
                    $scope.jvReverseObj.dataOfIssue = '';
                }
            })
        }
    });  
   


        $scope.reverseConfirm = function() {
        if ($scope.screenNames == "journalvoucher") {
            if ($scope.jvReverseObj.dataOfIssue != "") {
                if ($scope.jvReverseObj.narration != "") {
                    
                    var reverseValidationData = {
                            'voucherno' : $scope.jvReverseObj.jvNumber,
                            'voucherdt' : $scope.jvReverseObj.dataOfIssue,
                            'vouchertype' : 'JV'
                        }
                    $http.post('app/commonUtility/reverseValidation', reverseValidationData).success(function(data) {
                        if (data.success == true) {
                            $http.post('app/journalVoucher/reverseJV', $scope.jvReverseObj).success(function(datas) {
                                if (datas.success == true&&!datas.sErrorMessage.startsWith('System will not allow to post future year of entry')) {
                                    logger.logSuccess(datas.sErrorMessage);
                                    ngDialog.close();
                                    $state.reload();
                                } else if(datas.sErrorMessage.startsWith('System will not allow to post future year of entry')){
                                    logger.logError(datas.sErrorMessage);
                                    ngDialog.close();
                            }
                                
                                else {
                                    logger.logError(datas.sErrorMessage);
                                }
                            }).error(function(datas) {
                            });
                        } else {
                            logger.logError(data.message);
                        }
                    }).error(function(data) {
                    });
                } else {
                    logger.logError("Please Enter Remarks");
                }
            } else {
                logger.logError("Please Select JV Date!");
            }
        }
    }
    $scope.closeLPOReverseDialog = function() {
        ngDialog.close();
     };
     
     
     $scope.viewreversejv = function() {
         $scope.jvcode=$("#jvCode .selectivity-single-select-input").val();
         if($scope.jvcode =="" || $scope.jvcode ==undefined){
             logger.logError("Please select voucher");
         }else{
             ngDialog.open({
                 scope : $scope,
                 template : 'views/finance/transaction/journalVoucherPopview',
                 controller : $controller('journalVoucherViewCtrl', {
                     $scope : $scope,
                     sJvNumber: $scope.jvcode,
                     screenName: 'journalvocuher'
                         
                 }),
                 className : 'ngdialog-theme-plain',
                 showClose : false,
                 closeByDocument : false,
                 closeByEscape : false,
               //  preCloseCallback : $scope.getList
             });
         }
    };
     
     
     
     
     
     
     
});

app.controller('journalVoucherViewCtrl', function($scope, $http,ngDialog,logger,$location,sJvNumber,screenName,$timeout,$state,$controller) {
    
  //  var previousState = ngDialog.data.previousState;
    $scope.jvviewObj = {dataOfIssue:'', jvNumber:'',narration:''};
    $scope.jvviewObj.jvNumber = sJvNumber;
    $http.get('app/journalVoucher/getJournalVoucherViewData?journalNo='+sJvNumber).success(function(data) {
        if (data.viewJv == false) {
            logger.logError("Please Try Again");
        } else {
            $scope.journalVoucher=angular.copy(data);  
            console.log($scope.journalVoucher);
            $scope.totalCalculation();
        }
       }).error(function(data) {
      });
  
    $scope.totalCalculation = function(){
        $scope.totaltcDebit = 0.0;
        $scope.totalbcDebit =0.0;
        $scope.totaltcCredit =0.0;
        $scope.totalbcCredit =0.0;
        angular.forEach($scope.journalVoucher.tables, function(row, rowindex) {
            $scope.totaltcDebit = (parseFloat($scope.totaltcDebit)+parseFloat(row.tcDebitAmount)).toFixed(2);
            $scope.totalbcDebit = (parseFloat($scope.totalbcDebit)+parseFloat(row.bcDebitAmount)).toFixed(2);
            $scope.totaltcCredit =(parseFloat($scope.totaltcCredit)+parseFloat(row.tcCreditAmount)).toFixed(2);
            $scope.totalbcCredit =(parseFloat($scope.totalbcCredit)+parseFloat(row.bcCreditAmount)).toFixed(2);
    });
    }
    
    $scope.cancel1 = function() {
       ngDialog.close();
       
       ngDialog.open({
           scope : $scope,
           template : 'views/finance/transaction/transactionReverseDialog',
           controller : $controller('JournalVoucherReverseCtrl', {
               $scope : $scope,
               sJvNumber: $scope.jvviewObj.jvNumber,
               screenName: 'journalvoucher'
           }),
           className : 'ngdialog-theme-plain',
           showClose : false,
           closeByDocument : false,
           closeByEscape : false,
         //  preCloseCallback : $scope.getList
       });
    }
    
    
});

app.controller('tableViewCtrl', function($scope,$http, $filter,logger){
    $scope.$watch('journalVoucher.tables[trIndex].accountCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
                
            if(newValue == '10080001'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                    $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                    $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                    }).error(function(datas) {
                });
            }else if(newValue == '20010001' || newValue=='10070002' || newValue == '20040001' || newValue == '10040004'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                    $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                    $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                    }).error(function(datas) {
                });   
            }else if(newValue == '10070001'){
                $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                    $scope.journalVoucher.tables[$scope.$index].subAccountCodeList = datas;
                    $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=true;
                    $scope.journalVoucher.tables[$scope.$index].isSubAccountCodeCHA=true;

                    }).error(function(datas) {
                });   
            }else{
                $scope.journalVoucher.tables[$scope.$index].subAccountCodeList=[];
                $scope.journalVoucher.tables[$scope.$index].isSubAccountCode=false;

            }
            
            
                $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
                $scope.journalVoucher.tables[$scope.$index].attributeList=datas;
                if(newValue==oldValue){
                    $scope.isOnChange =false;
                }else{
                    $scope.isOnChange =true;
                }
                if(!$scope.viewJv || $scope.isOnChange){
                 /*  $scope.journalVoucher.tables[$scope.$index].voyageCode='';
                   $scope.journalVoucher.tables[$scope.$index].vesselCode='';
                   $scope.journalVoucher.tables[$scope.$index].sectorCode='';
                   $scope.journalVoucher.tables[$scope.$index].employeeCode='';
                   $scope.journalVoucher.tables[$scope.$index].portCode='';
                   $scope.journalVoucher.tables[$scope.$index].portSequence='';
                   $scope.journalVoucher.tables[$scope.$index].departmentCode='';
                   $scope.journalVoucher.tables[$scope.$index].agentCode='';
                   $scope.journalVoucher.tables[$scope.$index].countryCode='';
                   $scope.journalVoucher.tables[$scope.$index].customerCode='';
                   $scope.journalVoucher.tables[$scope.$index].supplierCode='';
                   $scope.journalVoucher.tables[$scope.$index].designationCode='';
                   $scope.journalVoucher.tables[$scope.$index].costCenter='';*/
                   /* Commented for Inter company transaction*/
                   /*$scope.journalVoucher.tables[$scope.$index].companyCode='';*/
                  /* $scope.journalVoucher.tables[$scope.$index].quantityGO='';
                   $scope.journalVoucher.tables[$scope.$index].quantityFO='';*/
                }
                
                    $scope.journalVoucher.tables[$scope.$index].isVoyage=false;
                    $scope.journalVoucher.tables[$scope.$index].isjvType=false;
                    $scope.journalVoucher.tables[$scope.$index].isVessel=false;
                    $scope.journalVoucher.tables[$scope.$index].isService=false;
                    $scope.journalVoucher.tables[$scope.$index].isEmployee=false;
                    $scope.journalVoucher.tables[$scope.$index].isPort=false;
                    $scope.journalVoucher.tables[$scope.$index].isDepartment=false;
                    $scope.journalVoucher.tables[$scope.$index].isAgent=false;
                    $scope.journalVoucher.tables[$scope.$index].isLocation=false;
                    $scope.journalVoucher.tables[$scope.$index].isCustomer=false;
                    $scope.journalVoucher.tables[$scope.$index].isSupplier=false;
                    $scope.journalVoucher.tables[$scope.$index].isDesignation=false;
                    $scope.journalVoucher.tables[$scope.$index].isCostCenter=false;
                    /* Commented for Inter company transaction*/
                    /*$scope.journalVoucher.tables[$scope.$index].isCompany=false;*/
                    $scope.journalVoucher.tables[$scope.$index].isQuantityGO=false;
                    $scope.journalVoucher.tables[$scope.$index].isQuantityFO=false;
                    $scope.journalVoucher.tables[$scope.$index].isPortSequence=false;
             
                angular.forEach($scope.journalVoucher.tables[$scope.$index].attributeList, function(row, rowindex) {
                    if(row.attributeName == "Voyage"){
                        $scope.journalVoucher.tables[$scope.$index].isVoyage=true;
                    }else if(row.attributeName == "Vessel"){
                        $scope.journalVoucher.tables[$scope.$index].isVessel=true;
                    }else if(row.attributeName == "Service"){
                        $scope.journalVoucher.tables[$scope.$index].isService=true;
                    }else if(row.attributeName == "Employee"){
                        $scope.journalVoucher.tables[$scope.$index].isEmployee=true;
                    }else if(row.attributeName == "Port"){
                        $scope.journalVoucher.tables[$scope.$index].isPort=true;
                    }else if(row.attributeName == "Department"){
                        $scope.journalVoucher.tables[$scope.$index].isDepartment=true;
                    }else if(row.attributeName == "Agent"){
                        $scope.journalVoucher.tables[$scope.$index].isAgent=true;
                    }else if(row.attributeName == "Location"){
                        $scope.journalVoucher.tables[$scope.$index].isLocation=true;
                    }else if(row.attributeName == "Customer"){
                        $scope.journalVoucher.tables[$scope.$index].isCustomer=true;
                    }else if(row.attributeName == "Supplier"){
                        $scope.journalVoucher.tables[$scope.$index].isSupplier=true;
                    }else if(row.attributeName == "Designation"){
                        $scope.journalVoucher.tables[$scope.$index].isDesignation=true;
                    }else if(row.attributeName == "Cost Center"){
                        $scope.journalVoucher.tables[$scope.$index].isCostCenter=true;
                    }else if(row.attributeName == "Company"){
                        $scope.journalVoucher.tables[$scope.$index].isCompany=true;
                    }else if(row.attributeName == "Quantity (MT) GO"){
                        $scope.journalVoucher.tables[$scope.$index].isQuantityGO=true;
                    }else if(row.attributeName == "Quantity (MT) FO"){
                        $scope.journalVoucher.tables[$scope.$index].isQuantityFO=true;
                    }else if(row.attributeName == "Port with Sequence"){
                        $scope.journalVoucher.tables[$scope.$index].isPortSequence=true;
                    }else if(row.attributeName == "JV Type"){
                        $scope.journalVoucher.tables[$scope.$index].isjvType=true;
                    }
                    });
                }).error(function(datas) {
            });
            debugger;
            angular.forEach($scope.accountHeadList, function(value, indexs) {
                debugger;
                if(newValue == value.id){
                    $scope.journalVoucher.tables[$scope.$index].currency=value.currency;
                    $http.get('app/commonUtility/getExchangeRate?currencyCode='+value.currency).success(function(data) {
                        debugger;
                        $scope.journalVoucher.tables[$scope.$index].exchangeRate=data;
                    }).error(function(data) {
                    });
                    
                }
            });
                
            }else{
                $scope.journalVoucher.tables[$scope.$index].subAccountCodeList=[];
            }
    });
    
    $scope.$watch('journalVoucher.tables[trIndex].currency', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) {
                //$scope.journalVoucher.tables[$scope.$index].exchangeRate=data;
            }).error(function(data) {
            });
            
        }
    });
});

app.controller('closureJVApprovalCtrl', function($state, $scope, $window, $rootScope, $location, $http, logger, $log, ngDialog,
	$modal, utilsService, $controller, $timeout, $filter) {

	$scope.dataLoopCount = 0;
	$scope.from = 0;
	$scope.to = 100;
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.hideUploadIcon = false;
	$scope.jvcode = '';

	$http.get('app/usermaster/getCompanyList?formCode=F0015').success(function(datas) {
		$scope.companyList = datas;
		var foundItemDest = $filter('filter')($scope.companyList, {
			baseCompany: 1
		})[0];
		$scope.pendingAcctData.companyCode = "C0001";
		if ($scope.pendingAcctData.companyCode != "") {
			$scope.getJVListUtilClosure($scope.pendingAcctData.companyCode);
		}
	}).error(function(datas) {
	});

	$scope.add = function() {
		$location.path('transaction/journalvoucher/add');
	};

	$scope.backToList = function() {
		$state.go('app.finance.transaction.journalvoucher.list');
	};

	$scope.getTranslationList = function() {
		$scope.dataLoopCount = 0;
		$scope.showEmptyLabel = false;
		$scope.from = 0;
		$scope.to = 100;
		$scope.rowCollection = [];
		$scope.JVNumberList = [];
		debugger;
		var url = 'app/journalVoucher/getPendingClosureList?formCode=' + 'F0015';
		$http.get(url).success(function(data) {
			if (data.success == true) {
				$scope.rowCollection = $scope.rowCollection.concat(data.lJournalVoucherBeanDTO);
				angular.forEach(data.lJournalVoucherBeanDTO, function(value, key) {
					$scope.JVNumberList.push(value);
				});
			}
		});
	};

	$scope.getTranslationList();


	$http.post('app/dashboard/getUserObj').success(function(datas) {
		$scope.userDetails = datas;
		let userId = $scope.userDetails.userId;
		let username = $scope.userDetails.username;
		$scope.user = userId + '-' + username;
	}).error(function(datas) {
	});

	$scope.getJVListUtilClosure = function() {

		$scope.rowCollection = [];

		if ($scope.pendingAcctData.companyCode != "") {

			var url = 'app/journalVoucher/getPendingClosureListwithCompany?formCode=' + 'F0015' + '&companyCode=' + $scope.pendingAcctData.companyCode;
			$http.get(url).success(function(data) {
				if (data.success == true) {
					$scope.rowCollection = $scope.rowCollection.concat(data.lJournalVoucherBeanDTO);
					angular.forEach(data.lJournalVoucherBeanDTO, function(value, key) {
						$scope.JVNumberList.push(value);
					});
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		} else {
			logger.logError("Please select company code");
		}

	};

	$scope.usercheck = false;
	var oldcheck, oldalert;
	var complist = [];
	var indlist = [];

	$scope.selectOne = function(position, displayedCollection) {
		if (indlist.includes(position)) {
			displayedCollection[position].isSelected = false;
			var splind = indlist.indexOf(position);
			indlist.splice(splind, 1);
			complist.splice(splind, 1);
		} else {
			if (complist.length == 0 && indlist.length == 0) {
				displayedCollection[position].isSelected = true;
				indlist.push(position);
				complist.push(displayedCollection[position].company);
			} else if (complist.includes(displayedCollection[position].company)) {
				displayedCollection[position].isSelected = true;
				indlist.push(position);
				complist.push(displayedCollection[position].company);
			} else {
				displayedCollection[position].isSelected = false;
				logger.logError("Please select the Drafts of same company..!");
			}

		}
	}



	$scope.popUpJV = {
		jvDate: '', jvNumber: '', narration: '', company: '', companyCode: '', companyLocation: '', dataOfIssue: '', approveDate: '', autoFlag: 'false',
		tables: [], files: [], userId: '', addblock: false, tradeflag: false, viewDisable: false
	}

	var consolidateJV = "";

	$scope.consoildateJV = function(displayedCollection) {
	
	var selectcount = 0;
	
		angular.forEach(displayedCollection, function(row, index) {
			if (row.isSelected) {
				if (consolidateJV == '') {
					consolidateJV = "'" + row.jvDraftNumber + "'";
					selectcount = selectcount+1;
				} else {
					consolidateJV = consolidateJV + ",'" + row.jvDraftNumber + "'";
					selectcount = selectcount+1;
				}
			}
		});

		if (selectcount > 1) {
			$http.get('app/journalVoucher/getClosureJVEditDataDraft?jvNumber=' + consolidateJV).success(function(data) {
				$scope.draft = true;
				$scope.isEdit1 = true;
				if ('Y' == data.autoFlag) {
					data.autoFlag = 'true';
				} else {
					data.autoFlag = 'false';
				}

				if (data.isEdit == false) {
					logger.logError("Please Try Again");
				} else {
					debugger;
					$scope.popUpJV = angular.copy(data);
					$scope.popUpJV.files = data.fileList;
					$scope.popUpJV.tables = [];
					angular.forEach(data.tables, function(row, rowindex) {
						$scope.popUpJV.tables.push(row);
					});
					$scope.totalCalculation();
				}
			}).error(function(data) {
			});

			ngDialog.open({
				template: 'views/finance/transaction/closureConsolidateJV',
				scope: $scope,
				data: $scope.popUpJV,
				className: 'ngdialog-theme-default',
				closeByEscape: false,
				controller: ['$scope', '$timeout', function($scope, $timeout) {
					$timeout(function() {
						angular.element(document.querySelector('.ngdialog-content'))
							.css({
								'width': '99%'
							});
					}, 5);
				}]
			})
		} else {
			logger.logError("Please select more than one draft to form the consolidated JV..!")
		}

	}
	
	// popup ok button
    
    $scope.$watch('popUpJV.dataOfIssue', function(value, oldValue) {
        $scope.selectedrow = [];
        var approvadate;
//        angular.forEach($rootScope.displayedCollection, function(row, index) {
//            var check = row.isSelected;
//            if (check == true) {
//              //  invdate=row.dataOfIssue;
//                check1 = row.isSelected;
//                // alert("hiiiiii");
//                delete row['select'];
//                $scope.selectedrow.push(row);
//               
//            } else {
//
//            }
//           // break;
//        });
        
       
        var year = (new Date).getFullYear();
        approvadate=$scope.popUpJV.dataOfIssue
    //    var resd =invdate;
    //    var res =invdate.split("/");
        var apr=approvadate.split("/");
        
        if(year<apr[2]){
           
            logger.logError("System will not allow to post future year of entry"+'\n'+approvadate+". Please select current year's date.");
            $scope.popUpJV.dataOfIssue=''; 
        } else {
            $http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + value).success(function(datas) {
                if (datas) {
                    logger.logError("Account closed for year " + apr[2]);
                    $scope.popUpJV.dataOfIssue  = '';
                }
            })
        }
    });

	$scope.totalCalculation = function() {
		$scope.totaltcDebit = 0.0;
		$scope.totalbcDebit = 0.0;
		$scope.totaltcCredit = 0.0;
		$scope.totalbcCredit = 0.0;
		angular.forEach($scope.popUpJV.tables, function(row, rowindex) {
			$scope.totaltcDebit = (parseFloat($scope.totaltcDebit) + parseFloat(row.tcDebitAmount)).toFixed(2);
			$scope.totalbcDebit = (parseFloat($scope.totalbcDebit) + parseFloat(row.bcDebitAmount)).toFixed(2);
			$scope.totaltcCredit = (parseFloat($scope.totaltcCredit) + parseFloat(row.tcCreditAmount)).toFixed(2);
			$scope.totalbcCredit = (parseFloat($scope.totalbcCredit) + parseFloat(row.bcCreditAmount)).toFixed(2);
		});
	}

	$scope.closePOPUP = function() {
		ngDialog.close();
	}


	//	if($scope.userDetails.username==row.createdName && row.closermodule=='N'){
	//	                    $scope.usercheck=true;
	//	                    draftdate=row.dataOfIssue;
	//	                    $scope.journalVoucher.jvDate=draftdate;
	//	                }else{
	//	                	$scope.usercheck=false;
	//	                	 jvdate=row.dataOfIssue;
	//	                	 $scope.journalVoucher.jvDate=jvdate;
	//	                     var year = (new Date).getFullYear();
	//	                     approvadate=jvdate
	//	                     var resd =jvdate;
	//	                     var res =jvdate.split("/");
	//	                     var apr=jvdate.split("/");
	//	                     
	//	                     if(year<apr[2]){
	//	                        
	//	                        // logger.logError("System will not allow to post future year of entry"+'\n'+approvadate+". Please select current year's date.");
	//	                         oldalert="System will not allow to post future year of entry"+'\n'+approvadate+". Please select current year's date.";
	//	                         oldcheck=true
	//	                     } else {
	//	                         $http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + jvdate).success(function(datas) {
	//	                             if (datas) {
	//	                                 //logger.logError("Account closed for year " + apr[2]);
	//	         
	//	                                 oldalert="Accounting period is closed. The draft JV date is " + jvdate;
	//	                                 oldcheck=true
	//	                             }
	//	                         })
	//	                     }
	//	                }

	$scope.$watch('journalVoucher.jvDate', function(value, oldValue) {
		$scope.selectedrow = [];
		var invdate, approvadate, check1;
		angular.forEach($rootScope.displayedCollection, function(row, index) {
			var check = row.isSelected;
			if (check == true) {
				//  invdate=row.dataOfIssue;
				check1 = row.isSelected;
				// alert("hiiiiii");
				delete row['select'];
				$scope.selectedrow.push(row);

			} else {

			}
			// break;
		});


		var year = (new Date).getFullYear();
		approvadate = $scope.journalVoucher.jvDate

		var apr = approvadate.split("/");

		if (year < apr[2]) {

			logger.logError("System will not allow to post future year of entry" + '\n' + approvadate + ". Please select current year's date.");
			$scope.journalVoucher.jvDate = '';
		} else {
			$http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + value).success(function(datas) {
				if (datas) {
					logger.logError("Account closed for year " + apr[2]);
					$scope.journalVoucher.jvDate = '';
				}
			})
		}
	});


	$scope.pendingApproveOK = function() {
		$scope.selectedrow = [];
		var fileUploadCheck = false;
		debugger;
		angular.forEach($rootScope.displayedCollection, function(row, index) {
			var check = row.isSelected;
			if (check == true) {
				// alert("hiiiiii");
				delete row['isSelected'];
				$scope.selectedrow.push(row);
			} else {

			}
		});
		if ($scope.journalVoucher.jvDate != undefined) {
			if (!oldcheck) {
				if ($scope.selectedrow.length > 0) {
					$scope.isValidateSucess = true;
					// $scope.validateDataforApproveRecord($scope.selectedrow);
					debugger;

					if ($scope.isValidateSucess) {

						$http.get('app/journalVoucher/fileUploadCheck?jvNumber=' + $scope.selectedrow[0].jvDraftNumber).success(function(result) {

							if (result.success == true) {

								var purchaseInvCodes = "";
								$scope.lPurchaseInvoiceBean = $scope.selectedrow;
								// $scope.purchaseInvoiceData = $scope.lPurchaseInvoiceBean;
								debugger;
								for (var iRowCtr = 0; iRowCtr < $scope.lPurchaseInvoiceBean.length; iRowCtr++) {
									// if
									// ($scope.lPurchaseInvoiceBean[iRowCtr].approveStatus
									// != "Y") {
									if (purchaseInvCodes == "") {
										purchaseInvCodes = $scope.lPurchaseInvoiceBean[iRowCtr].jvDraftNumber; // creditNoteCode
									} else {
										purchaseInvCodes += "," + $scope.lPurchaseInvoiceBean[iRowCtr].jvDraftNumber;// creditNoteCode
									}
									// }
								}
								console.log("$scope.lCreditNoteBean::::::::::::creditnoteCodes:::::::::::::");
								// alert($scope.purchaseInvoiceData.approveDate);
								if ($scope.journalVoucher.jvDate != undefined && $scope.journalVoucher.jvDate != '') {
									if (purchaseInvCodes != "") {
										$http.get('app/journalVoucher/approveJV?jvNumber=' + purchaseInvCodes + '&approveDate=' + $scope.journalVoucher.jvDate).success(function(result) {

											if (result) {
												logger.logSuccess("Approve Record Successfully!");
												ngDialog.close();
												$scope.getTranslationList();
												// $scope.getCreditNoteListUtil();
											} else {
												logger.logError("Approve Record Un Successfull");
												ngDialog.close();
												// $location.path("/transaction/creditnotehdr/pendingApprovalList");
												$scope.getTranslationList();
											}
										}).error(function(data) {
											console.log("data" + data);
										});
									} else {
										logger.logError("Record is Already Approved...");
									}
								} else {
									logger.logError("Please Select Approve Date....");
								}

							} else {
								logger.logError("The Supporting file is not uploaded.");
								ngDialog.close();
								$scope.getTranslationList();
							}

						}).error(function(data) {

						});

					} else {
						logger.logError("Some of the selected row(s) not entered properly...");
					}

				} else {
					logger.logError("Please Select Atleast one row!...");
				}
			} else {
				logger.logError(oldalert);
			}
		} else {
			logger.logError("Please select the approve date to proceed...");
		}

	}

	// approve End

	$scope.validateDataforApproveRecord = function(selectedrow) {
		angular.forEach(selectedrow, function(row, index) {
			$scope.isBreak = true;
			if ($scope.isBreak) {
				if (row.purchaseDraftNo != "" && row.purchaseDraftNo != null) {
					$scope.isValidateSucess = true;
				} else {
					$scope.isValidateSucess = false;
					$scope.isBreak = false;
				}
			}
		});
	}
	$scope.closeDialogOK = function() {
		$scope.getTranslationList();
		ngDialog.close();
	}

	$scope.deleteRow = function(journalVoucherId, index) {
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/journalVoucher/deleteJournalVoucher';
			$http({
				url: myURL,
				data: journalVoucherId,
				method: 'post',
				dataType: 'json',
				headers: {
					'Accept': 'application/json',
					'Content-Type': 'application/json'
				}
			}).success(function(data) {
				if (data == true) {
					$scope.displayedCollection.splice(index, 1);
					logger.logSuccess("Journal Voucher Deleted Successfully");
				} else
					logger.logError("Error in Delete Journal Voucher!");
			}).error(function(data) {
				logger.logSuccess("Error in Delete Journal Voucher!");
			});
		}, function(reason) {
			console.log('Modal promise rejected. Reason: ', reason);
		});

	};

	$scope.journalVoucher = {
		jvDate: '',
		narration: '',
		company: '',
		companyCode: '',
		dataOfIssue: '',
		isEdit: false,
		tables: []

	}

	$scope.PendingJournalVoucher = function(jvNumber, IndexVal) {
		$location.path("/transaction/journalvoucher/Approvel/" + jvNumber);
	}

	$scope.saveDraft = function(journalVoucherForm, journalVoucherData, tables) {
		$scope.popUpJV.viewDisable = true;
		console.log(consolidateJV);

//		var subaccountcheck = false;
		//		if ($scope.journalVoucher.files.length > 0) {
		//			angular.forEach(tables, function(tables, index) {
		//				if (tables.isSubAccountCode && tables.isSubAccountCodeCHA && tables.subAccountCode == '') {
		//					subaccountcheck = true;
		//				}
		//			});
		//		}

		//		if ($scope.journalVoucher.files.length == 0) {
		//			logger.logError("The Supporting file is not uploaded.");
		//			$scope.journalVoucher.viewDisable = false;
		//		} else if (subaccountcheck) {
		//			logger.logError("Sub account code Field is Required");
		//			$scope.journalVoucher.viewDisable = false;
		//		} else {

if($scope.popUpJV.dataOfIssue != undefined && $scope.popUpJV.dataOfIssue != ''){
		$scope.popUpJV.formCode = $('#form_code_id').val();
		if ($scope.totalbcDebit == $scope.totalbcCredit) {
			$http.post('app/journalVoucher/addDraft', $scope.popUpJV).success(function(result) {
				if (result.success) {
					$scope.closePOPUP();
					result.code = result.journalNo;
					
					var frmData = new FormData();
							frmData.append("consolidatedDrafts", consolidateJV);
							frmData.append("draftJV", result.code);
							$.ajax({
								type: "POST",
								url: "app/journalVoucher/updateConsolidatedClosureDraft",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
								}
							});
							
//					if ($scope.files.length > 0) {
//
//						angular.forEach($scope.files, function(files, index) {
//							var frmData = new FormData();
//							frmData.append("file", files);
//							frmData.append("quotation", result.code);
//							$.ajax({
//								type: "POST",
//								url: "app/Quotation/saveuploadfile",
//								data: frmData,
//								contentType: false,
//								processData: false,
//								success: function(result) {
//									logger.logSuccess("Created successfully!");
//									$location.path("/transaction/journalvoucher/list");
//								}
//							});
//						});
//
//					}
					logger.logSuccess("Journal Voucher Draft added successfully..!");
					$location.path('transaction/journalvoucher/list');
					var journalNo = result.journalNo;
				} else {
					if (result.message != null)
						logger.logError(result.message);
					else
						logger.logError("Journal Voucher unable to add..!");
				}
			}).error(function(data) {
				console.log("data" + data);
			});
		} else {
			logger.logError("Total BC Debit and Total BC Credit should be equal");
		}
		} else {
			logger.logError("Please select the Issue date..!");
		}

	};


});


app.controller('recurringJVCntrl', function($scope, $timeout, $stateParams, sharedProperties, toaster,$filter, $rootScope, $http, $location, logger, $state,	    ngDialog, $controller, $injector, validationService) {
	    $scope.journalVoucher = {
	        journalNo: '',
	        monthCount: '',
	        datetables: [],
	        dateList: []
	    };

	    var today = new Date();
	    var dd = today.getDate();
	    var mm = today.getMonth() + 1;
	    var yyyy = today.getFullYear();

	    if (dd < 10) {
	        dd = '0' + dd;
	    }
	    if (mm < 10) {
	        mm = '0' + mm;
	    }

	    today = dd + '/' + mm + '/' + yyyy;

	    $scope.rowCollection1 = [];

	    $scope.monthList = [
	        { id: '1', text: '1' },
	        { id: '2', text: '2' },
	        { id: '3', text: '3' },
	        { id: '4', text: '4' },
	        { id: '5', text: '5' },
	        { id: '6', text: '6' },
	        { id: '7', text: '7' },
	        { id: '8', text: '8' },
	        { id: '9', text: '9' },
	        { id: '10', text: '10' },
	        { id: '11', text: '11' },
	        { id: '12', text: '12' }
	    ];

	    $scope.$watch('journalVoucher.datetables', function(newValue, oldValue) {
	        angular.forEach($scope.journalVoucher.datetables, function(item, trIndex) {
	            if (item.dataOfIssue && item.dataOfIssue != '') {
	                var today = new Date();
	                today.setHours(0, 0, 0, 0);
	                var toDateParts = item.dataOfIssue.split("/");
	                var toDate = new Date(
	                    toDateParts[2],
	                    toDateParts[1] - 1,
	                    toDateParts[0]
	                );
	                if (toDate < today) {
	                    logger.logError("The date should be the current date or a future date.");
	                    $scope.journalVoucher.datetables[trIndex].dataOfIssue = "";
	                }
	            }
	        });
	    }, true);

	    $scope.journalVoucher.journalNo = $rootScope.journalVoucherId;

	    $scope.closeUpload1 = function() {
	        $scope.journalVoucher.datetables = [];
	        ngDialog.close();
	    };

	    $scope.$watch('journalVoucher.monthCount', function(newValue, oldValue) {
	        if (newValue && newValue > 0) {
	            $scope.journalVoucher.datetables = [];
	            for (let i = 0; i < newValue; i++) {
	                $scope.journalVoucher.datetables.push({
	                    dataOfIssue: ''
	                });
	            }
	        }
	    });

	    $scope.updateDataPopup = function() {
	        $scope.tempList = [];
	        var isValid = true;
	        var messages = [];

	        if ($scope.journalVoucher.datetables.length === 0) {
	            logger.logError('Date entries are required.');
	            return;
	        }

	        angular.forEach($scope.journalVoucher.datetables, function(entry, index) {
	            if (!entry.dataOfIssue) {
	                isValid = false;
	                messages.push('Date is required for row ' + (index + 1) + '.');
	            }
	        });

	        if (!isValid) {
	            logger.logError(messages.join('\n'));
	            return;
	        }

	        $scope.journalVoucher.dateList = $scope.journalVoucher.datetables;

//	            $stateParams.tenantid + '/app/journalVoucher/addRecurringJV',
	        $http.post('app/journalVoucher/addRecurringJV',$scope.journalVoucher).success(function(result) {
	            if (result.success) {
	                logger.logSuccess("Journal Voucher added successfully..!");
	                $location.path(
//	                    $stateParams.tenantid + '/transaction/journalvoucher/list'
	                    '/transaction/journalvoucher/list'
	                );
	                $scope.getTranslationList();
	                $scope.closeUpload1();
	            } else {
	                if (result.message != null)
	                    logger.logError(result.message);
	                else
	                    logger.logError("Journal Voucher unable to add..!");
	            }
	        }).error(function(data) {
	            console.log("data" + data);
	        });
	    };

	});

