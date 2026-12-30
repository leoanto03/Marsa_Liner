    app.controller('soaAdvtoSuppCtrl', function($scope, $rootScope,$http, logger, $log, ngDialog, $modal, $window,$location,$filter,$timeout,$controller) {
        $scope.soaadvtosupp={
        		companyCode : 'C0001',
                fromDate:'01/01/2025',
                toDate:'',
                company:'',
                supplier:''
             }
        
        $scope.rowCollection = [];
        $scope.displayedCollection = [];
        
     // Hide sections initially
        $scope.showReportSection = false;
        
        $scope.itemsByPage = 100;
        
        $scope.supplierList = [];

        $scope.formreset = function () {

            // Reset form model
            $scope.soaadvtosupp = {
                companyCode: 'C0001',
                fromDate: '',
                toDate: '',
                supplier: ''
            };

            // Reset lists
            $scope.rowCollection = [];
            $scope.displayedCollection = [];
            $scope.voyageList = [];
            $scope.voyageDetails = {};
            
            // Hide sections
            $scope.showReportSection = false;

            // Clear date inputs (if using jQuery datepicker)
            $('#fromDate').val('');
            $('#toDate').val('');
        };

        $http.get('app/usermaster/getCompanyList?formCode=' + 'F0166').success(function(datas) {
            $scope.companyList = datas;

            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 1
            })[0];
            $scope.soaadvtosupp.companyCode = foundItemDest.id;
        }).error(function(datas) {
        });
        
        $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
            }).error(function(datas) {
        });   

        $timeout(function () {

            $('#voyprof_fromDate').datetimepicker({
                format: 'DD/MM/YYYY',
                pickTime: false
            });

            $('#voyprof_toDate').datetimepicker({
                format: 'DD/MM/YYYY',
                pickTime: false
            });

        }, 100);

        
        $scope.totals = {};

        $scope.computeTotals = function(list) {
            var keys = [
                'days0to7','days8to15','days16to30','days31to60',
                'days61to90','days91to120','days121andabove',
                'unAdjusted','totalAmount','ledgerAmount','overDue'
            ];
            var t = {};
            keys.forEach(function(k){ t[k] = 0; });

            list.forEach(function(row) {
                keys.forEach(function(k){
                    t[k] += (parseFloat(row[k]) || 0);
                });
            });
            $scope.totals = t;
        };
        
        $scope.viewsoaadvtosupp = function () {

            $scope.soaadvtosupp.fromDate = '01/01/2025';
            $scope.soaadvtosupp.toDate = $('#toDate').val();
            
            // VALIDATION BLOCK
            
//            if (!$scope.soaadvtosupp.supplier) {
//                logger.logError("Please select Supplier");
//                return;
//            }
            
            if (!$scope.validateDateRange()) {
                return;
            }

            // Convert empty string to null
            if (!$scope.soaadvtosupp.fromDate || $scope.soaadvtosupp.fromDate.trim() === '') {
                $scope.soaadvtosupp.fromDate = null;
            }

            if (!$scope.soaadvtosupp.toDate || $scope.soaadvtosupp.toDate.trim() === '') {
                $scope.soaadvtosupp.toDate = null;
            }
            
            $http.post('app/soaAdvtoSupp/getsoaAdvtoSuppReport', $scope.soaadvtosupp).success(function (data) {
                    if (data.success) {

                        $scope.rowCollection = data.soaAdvtoSuppBeanList;
                        $scope.computeTotals($scope.rowCollection);   
                        $scope.displayedCollection =
                            [].concat($scope.rowCollection);
                        
                        // SHOW sections
                        $scope.showReportSection = true;

                    } else {
                        logger.logError("No Records Found!");
                        $scope.showReportSection = false;
                    }

                }).error(function () {
                    logger.logError("Error Please Try Again");
                });
        };
        
        $scope.exportExcel = function(){
        	
        	 $scope.soaadvtosupp.fromDate = '01/01/2025';
             $scope.soaadvtosupp.toDate = $('#toDate').val();
             
             // VALIDATION BLOCK
             
//             if (!$scope.soaadvtosupp.supplier) {
//                 logger.logError("Please select Supplier");
//                 return;
//             }
             
             if (!$scope.validateDateRange()) {
                 return;
             }
        	
        	 $http.post('app/soaAdvtoSupp/exportExcel', $scope.soaadvtosupp).success(function(data) {
        		 
        		 $scope.exportedFileName = data;  // store for binding	
             	
                 if($scope.exportedFileName && $scope.exportedFileName !== ""){
                  // trigger <a> click
                     $timeout(function() {
                         $('#soaadvtosupp').simulateClick('click')
                     }, 100);                   
                     logger.logSuccess("Exported successfully!");
                 }else{
                     logger.logSuccess("Failed to export");
                 }
        		 
        	 }).error(function () {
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
        
        $scope.validateDateRange = function () {

            var from = '01/01/2025';
            var to   = $('#toDate').val();

            if (!to) {
                logger.logError("Please select To Date");
                return false;
            }
            return true;
        };        
        
        
     // ── Supplier Breakdown Popup ──────────────────────────────────────────────
        $scope.openSupplierBreakup = function(row) {

            $scope.soaadvtosupp.fromDate = '01/01/2025';
            $scope.soaadvtosupp.toDate   = $('#toDate').val();

            var payload = {
                companyCode : $scope.soaadvtosupp.companyCode,
                fromDate    : $scope.soaadvtosupp.fromDate,
                toDate      : $scope.soaadvtosupp.toDate,
                supplier    : row.supplier ? row.supplier.split('-')[0].trim() : null
            };

            $http.post('app/soaAdvtoSupp/getsoaAdvtoSuppReportBreakUp', payload)
                .success(function(data) {
                    if (data.success) {
                        $scope.breakupSupplierName  = row.supplier;
                        $scope.breakupAsOnDate      = $scope.soaadvtosupp.toDate;
                        $scope.breakdownList        = data.soaAdvtoSuppBeanList;   // ageing buckets
                        $scope.breakupList          = data.soaBreakupBeanList;     // invoice + payment lines
                        $scope.breakupSummary       = data.summary;                // totals row

                        // Open modal
                        $scope.breakupModal = $modal.open({
                            templateUrl : 'supplierBreakupModal',
                            scope       : $scope,
                            size        : 'lg',                  // Bootstrap lg
                            windowClass : 'modal-xl',           // custom extra-wide class
                            backdrop    : 'static'
                        });
                    } else {
                        logger.logError("No Records Found for this Supplier!");
                    }
                }).error(function() {
                    logger.logError("Error Please Try Again");
                });
        };

        $scope.closeBreakupModal = function() {
            if ($scope.breakupModal) {
                $scope.breakupModal.close();
            }
        };
    });