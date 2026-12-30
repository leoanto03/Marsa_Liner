app.controller('QuoteinvAddCtrl', function($scope, $stateParams,validationService, toaster, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService) 
        { 
    
    
    $scope.quoteinv = {
            quoteno:'',
            general:'',
                }
        
    $scope.Quotationnolist = [];
    $scope.generalinvoiceList = [];
   /* $scope.TypeList = [
        {id:'1',text:'BUY'},
        {id:'2',text:'SELL'}];
    $scope.DFtypeList = [
        {id:'1',text:'JV with slot operator'},
        {id:'2',text:'MARSALINER with slot operator'},
        {id:'3',text:'DF with MARSALINER'},
        {id:'4',text:'DF with JV'}
    ];
    $scope.contractList = [
        {id:'1',text:'Multiple Port Pair'},
        {id:'2',text:'Round Trip'},
        {id:'3',text:'Legwise'}
    ];
    $scope.BAFList = [
        {id:'1',text:'YES'},
        {id:'2',text:'NO'}
    ];
    
    $scope.getWeightType =[
        {Type:'REFER',text:'REFER'},
        {Type:'IMCO 5.1',text:'IMCO 5.1'},
        {Type:'IMCO',text:'IMCO'}
    ];*/
    
  
   /* $scope.$watch('quotation.type', function(newValue, oldValue) {
        
        if (newValue != '' && newValue != undefined) {
            $http.get('app/deadFreightQuotation/cust&supplier?type='+newValue).success(function(datas) {
                $scope.customerList = datas.customerList;
                $scope.cleardata('mloshortname_id');
            });
        }
        
    });*/
    
    
    $http.get('app/Quotationandinvoice/getQuotationNo').success(function(datas) {
        $scope.Quotationnolist = datas.lQuotationBean;
    });
    
    
    $http.get('app/Quotationandinvoice/getGeneralinv').success(function(datas) {
        $scope.generalinvoiceList = datas.lQuotationBean1;
    });
                 
        $scope.getOptionId = function(option) {
            return option.id;
        };

     /*   $scope.dropdownvalue = function() {
            $scope.edit = false;
            $scope.quotation = {
                    
                    dfRate:0.0,
                    dfTeus:0.0,
                    mtRate:0.0,
                    mtTeus:0.0,
                    dfWeight:0.0,
                    dfAmount:0.0,
                    remarks:'',
                    operatorCode:'',
                    customer:'',
                    dftype:'',
                    baf:'',
                    bafDetails:'',
                    type:'',
                    option:'',
                    isDraft : '',
                    chargesDetails:[{sector:'',pol:'',pod:'',subValidfroms:'',subValidTos:'',
                        portList : [],premarks:''
                            //,exvol:0.0
                            }] 
            }
  */
        $scope.saveForm = function() {
        $http.post('app/Quotationandinvoice/saveQuoteandinv', $scope.quoteinv).success(function(result) {
            if (result) {
                logger.logSuccess("Data Saved Successfully!");
            } else {
                logger.logError("Data Already Saved!");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again!");
        });

    }
        
        $scope.exportExcel=function(){
            
                  $http.post("app/Quotationandinvoice/generateExcel",$scope.quoteinv).success(function(response) {
                                 $('#QuotationExport').append('<a id="tbExcelExport" stype="display:none" href="filePath/QuoteInvoice.xlsx" download="QuoteInvoice.xlsx"></a>');
                                          $("#tbExcelExport").bind('click', function() {
                                          });
                                          $('#tbExcelExport').simulateClick('click');
                          
                                   }).error(function(result) {
                                       logger.logError("Error Please Try Again");
                                   });
                                                 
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

        }

       
   


        });