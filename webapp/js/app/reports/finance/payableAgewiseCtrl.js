
'use strict';
app.controller('payableAgewiseCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log,
        ngDialog, $modal, $location, $sce, $filter,$timeout,utilsService) {
    
    $('#ap_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#ap_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $scope.apAgewise = {
            fromDate:'',
            toDate : '',
            supplierCode:'',
            companyCode:'',
            currency:'USD',
            withZero:true,
            objCompanyCodes:[],
            paycheck:false,
            payexcheck:false,
            payexnewcheck:false

    };

    // ── Currency filter (USD default / AED) ──────────────────────────────────
    // The grid always loads both currencies; only the selected currency's
    // columns are kept visible. The same currency is sent to the server so the
    // Excel export emits a single-currency layout.
    $scope.usdColsMain = ['below15Days','days30','days45','days60','days90','days180','above180days','total'];
    $scope.aedColsMain = ['below15DaysAed','days30Aed','days45Aed','days60Aed','days90Aed','days180Aed','above180daysAed','totalAed'];
    $scope.usdColsDtl  = ['below15Days','days30','days45','days60','days90','days180','above180days','balanceAmount'];
    $scope.aedColsDtl  = ['below15DaysAed','days30Aed','days45Aed','days60Aed','days90Aed','days180Aed','above180daysAed','balanceAmountAed'];

    $scope.applyCurrencyColumns = function(gridId, usdCols, aedCols) {
        var $grid = $('#' + gridId);
        if (!$grid.length || !$grid[0].grid) { return; }
        var isAed = ($scope.apAgewise.currency === 'AED');
        $grid.jqGrid('showCol', isAed ? aedCols : usdCols);
        $grid.jqGrid('hideCol', isAed ? usdCols : aedCols);
        // hideCol shrinks the grid to just the remaining columns' width, leaving a
        // large blank area on the right. Re-fit to the container width and let the
        // visible columns stretch to fill it.
        var containerWidth = $grid.closest('.ui-jqgrid').parent().width();
        if (containerWidth > 0) {
            $grid.jqGrid('setGridWidth', containerWidth, true);
        }
    };

    $scope.onCurrencyChange = function() {
        $scope.applyCurrencyColumns('apAgewiseReportGrid', $scope.usdColsMain, $scope.aedColsMain);
    };

    $scope.reset = function() {
        $scope.apAgewise = { currency: 'USD', withZero: true };
        $("#apAgewiseReportGrid").jqGrid('clearGridData');
        $scope.cleardata('txtCompanyCode');
    };
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    
    $scope.getDropDownList = function() {
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(data) {  
/*        $http.get('app/trialBalance/getCompanyList').success(function(data) {*/
            $scope.companyList = data;
            
            var defaultCompany = data.find(function(c) { return c.baseCompany === 1; });
            var defaultId = defaultCompany ? defaultCompany.id : (data.length ? data[0].id : null);
            if (defaultId) {
                $scope.apAgewise.objCompanyCodes = [defaultId];
                $scope.apAgewise.companyCode = defaultId;
            }
            
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.          
            	 $("#txtCompanyCode option").each(function() {
            	        $(this).prop('selected', $scope.apAgewise.objCompanyCodes.indexOf($(this).val().replace('string:', '')) !== -1);
            	    });
            	$("#txtCompanyCode").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) { 
                    	$timeout(function() {
                        var selectedValues = $("#txtCompanyCode").val() || [];
                        var cleanValues = selectedValues.map(function(v) { return v.replace('string:', ''); });
                        $scope.apAgewise.companyCode = cleanValues.join(",");
                        $scope.apAgewise.objCompanyCodes = cleanValues;
                    });
                    }
                  });
                
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                
                }, 2, false);
        }).error(function(data) {
        });
        
        
    };
    $scope.getDropDownList();
    /**
     * view Report
     */
    $scope.viewAPPayableAgewise=function(){
    	$scope.apAgewise.paycheck=true;
        debugger;
        $scope.apAgewise.fromDate = $('#fromDate').val();
        $scope.apAgewise.toDate = $('#toDate').val();
        if($scope.apAgewise.toDate != '' && $scope.apAgewise.companyCode !='' ){
            debugger;
            $http.post('app/apAgewise/getApAgewiseHdr', $scope.apAgewise).success(function(data) {
                if(data.success){
                    $("#apAgewiseReportGrid").jqGrid('clearGridData'); 
                    $scope.populateAPPayableAgewiseGrid(data.lPayableAgewiseHdrList);
                    $scope.apAgewise.paycheck=false;
                }else{
                    logger.logError("No data found");
                    $scope.apAgewise.paycheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.apAgewise.paycheck=false;
            });
        }else{
                if($scope.apAgewise.toDate =='' && $scope.apAgewise.companyCode =='')                    
                    logger.logError("Please select Company and valid to date");
                else if($scope.apAgewise.companyCode =='')
                    logger.logError("Please select Company");
                else if($scope.apAgewise.toDate == '')
                    logger.logError("Please select valid to date");
                $scope.apAgewise.paycheck=false;
        }
    }
    
    $scope.populateAPPayableAgewiseGrid = function(hdrData){
    var data=[];
    $("#apAgewiseReportGrid").jqGrid({
        data: hdrData,
        datatype: "local",
        multiboxonly: true,
        autowidth: true,
        height: '100%',
        rowList: [50, 100, 150, 300, 500, "1000000:All"],
        rowNum: 150,
        multiselect: false,
        loadonce: true,
        gridview:true,
        colNames: ['Supplier Code','Supplier Name','Below 15 Days','Below 15 Days AED','Days 30','Days 30 AED','Days 45','Days 45 AED','Days 60','Days 60 AED','Days 90','Days 90 AED','Days 180','Days 180 AED','Above 180 Days','Above 180 Days AED','Balance','Balance AED'] ,
        colModel:[
			{
				name: 'supplierCode', index: 'supplierCode', width: 80, align: "left", searchoptions: { sopt: ['cn'] },
				cellattr: function(rowId, tv, rawObject, cm, data) {
					var color;
					if (rawObject.supplierCode == 'TOTAL') {
						color = 'yellow';
					}
					if (color == 'yellow') {
						return 'style="background-color:' + color + ';"';
					}
				},
				formatter: function(cellvalue, options, rowObject) {
					if (cellvalue && cellvalue !== 'TOTAL') {
						var name = (rowObject.supplierName || '').replace(/'/g, "\\'");
						return '<a href="javascript:void(0)" onclick="angular.element(document.getElementById(\'apAgewiseReportGrid\')).scope().openSupplierBreakup(\'' + cellvalue + '\',\'' + name + '\')" style="color:#2c6496;text-decoration:underline;cursor:pointer;">' + cellvalue + '</a>';
					}
					return cellvalue;
				}
			},
            {name:'supplierName',index:'supplierName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
            {name:'below15Days',index:'below15Days',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false},
            {name:'below15DaysAed',index:'below15DaysAed',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false,formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

            {name:'days30',index:'days30',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false,formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            {name:'days30Aed',index:'days30Aed',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false,formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

            {name:'days45',index:'days45',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false,formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            {name:'days45Aed',index:'days45Aed',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false,formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

            {name:'days60',index:'days60',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false,formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            {name:'days60Aed',index:'days60Aed',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false,formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

            {name:'days90',index:'days90',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false,formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            {name:'days90Aed',index:'days90Aed',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false,formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

            {name:'days180',index:'days180',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false,formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            {name:'days180Aed',index:'days180Aed',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false,formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

            {name:'above180days',index:'above180days',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false,formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            {name:'above180daysAed',index:'above180daysAed',width:60,align:"right",searchoptions:{sopt:['cn']},hidden:false,formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

			//{
			//	name: 'totalinvoiced', index: 'totalinvoiced', width: 60, align: "right", searchoptions: { sopt: ['cn'] }, hidden: false,
			//	cellattr: function(rowId, tv, rawObject, cm, data) {
			//		var color;
			//		if (rawObject.supplierCode == 'TOTAL') {
			//			color = 'yellow';
			//		}
			//		if (color == 'yellow') {
			//			return 'style="background-color:' + color + ';"';
			//		}
			//	}
			//},
			//{
			//	name: 'totalpaid', index: 'totalpaid', width: 60, align: "right", searchoptions: { sopt: ['cn'] }, hidden: false,
			//	cellattr: function(rowId, tv, rawObject, cm, data) {
			//		var color;
			//		if (rawObject.supplierCode == 'TOTAL') {
			//			color = 'yellow';
			//		}
			//		if (color == 'yellow') {
			//			return 'style="background-color:' + color + ';"';
			//		}
			//	}
			//},
			{
				name: 'total', index: 'total', width: 60, align: "right", searchoptions: { sopt: ['cn'] }, hidden: false,
				cellattr: function(rowId, tv, rawObject, cm, data) {
					var color;
					if (rawObject.supplierCode == 'TOTAL') {
						color = 'yellow';
					}
					if (color == 'yellow') {
						return 'style="background-color:' + color + ';"';
					}
				}, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
			},
			{
				name: 'totalAed', index: 'totalAed', width: 60, align: "right", searchoptions: { sopt: ['cn'] }, hidden: false,
				cellattr: function(rowId, tv, rawObject, cm, data) {
					var color;
					if (rawObject.supplierCode == 'TOTAL') {
						color = 'yellow';
					}
					if (color == 'yellow') {
						return 'style="background-color:' + color + ';"';
					}
				}, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }
			}
            ],
        pager: "#apAgewiseReportGridPage",
        viewrecords: true,
        ignoreCase: true,
        subGrid: true,
        subGridOptions: {
            "plusicon" : 'ui-icon-plus',
            "minusicon" : 'ui-icon-minus'
        },
        //footerrow: true,
       
        subGridRowExpanded: function(subgrid_id, row_id) {
            var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
            pager_id = "p_"+subgrid_table_id;
            // Use getLocalRow to read the underlying data (not the rendered HTML, since
            // the formatter wraps supplierCode in an <a> link for the popup click).
            var rowData = jQuery('#apAgewiseReportGrid').jqGrid('getLocalRow', row_id);
            $scope.apAgewise.supplierCode = rowData.supplierCode;
                
            $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
            $http.post('app/apAgewise/getApAgewiseDtl',$scope.apAgewise).success(function(data) {
             if(data.success){
                 var dtlDataList =data.lPayableAgewiseDtlList;
                 $("#"+subgrid_table_id).jqGrid({
                 datatype: "local",
                 data: dtlDataList,
                 colNames: ['Invoice No','Invoice Date','Below 15 Days','Below 15 Days AED','Days 30','Days 30 AED','Days 45','Days 45 AED','Days 60','Days 60 AED','Days 90','Days 90 AED','Days 180','Days 180 AED','Above 180 Days','Above 180 Days AED','Balance Amount','Balance Amount AED'],
                 colModel: [
                	  {name:'invoiceNo',index:'invoiceNo',width:80,align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},
                	  {name:'invoiceDate',index:'invoiceDate',width:80,align:"left",searchoptions:{sopt:['cn']}},

                	  {name:'below15Days',index:'below15Days',width:60,align:"right",searchoptions:{sopt:['cn']}},
                	  {name:'below15DaysAed',index:'below15DaysAed',width:60,align:"right",searchoptions:{sopt:['cn']},formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                	  {name:'days30',index:'days30',width:60,align:"right",searchoptions:{sopt:['cn']}},
                	  {name:'days30Aed',index:'days30Aed',width:60,align:"right",searchoptions:{sopt:['cn']},formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                	  {name:'days45',index:'days45',width:60,align:"right",searchoptions:{sopt:['cn']}},
                	  {name:'days45Aed',index:'days45Aed',width:60,align:"right",searchoptions:{sopt:['cn']},formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                	  {name:'days60',index:'days60',width:60,align:"right",searchoptions:{sopt:['cn']}},
                	  {name:'days60Aed',index:'days60Aed',width:60,align:"right",searchoptions:{sopt:['cn']},formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                	  {name:'days90',index:'days90',width:60,align:"right",searchoptions:{sopt:['cn']}},
                	  {name:'days90Aed',index:'days90Aed',width:60,align:"right",searchoptions:{sopt:['cn']},formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                	  {name:'days180',index:'days180',width:60,align:"right",searchoptions:{sopt:['cn']}},
                	  {name:'days180Aed',index:'days180Aed',width:60,align:"right",searchoptions:{sopt:['cn']},formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                	  {name:'above180days',index:'above180days',width:60,align:"right",searchoptions:{sopt:['cn']}},
                	  {name:'above180daysAed',index:'above180daysAed',width:60,align:"right",searchoptions:{sopt:['cn']},formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                	  {name:'balanceAmount',index:'balanceAmount',width:60,align:"right",searchoptions:{sopt:['cn']},formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
                	  {name:'balanceAmountAed',index:'balanceAmount',width:60,align:"right",searchoptions:{sopt:['cn']},formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}}
                	]
,
                 autowidth: true,
                 height: '100%',
                 pager: pager_id,
                 sortname: 'num',
                 sortorder: "asc",
                 // transaction level
                 subGrid: false,
                 onCellSelect: function(rowid, iCol){
                     var cm = jQuery("#"+subgrid_table_id).jqGrid("getGridParam", "colModel");
                     var invoiceNoCell = jQuery("#"+subgrid_table_id).jqGrid("getCell", rowid, "invoiceNo");
                     var colName = cm[iCol];
                     if(colName.name=="invoiceNo"){
                         utilsService.reportVoucherPrint(invoiceNoCell);
                     }
                 }
                 }).jqGrid('setGridParam', { data : dtlDataList }).trigger("reloadGrid");
                 $scope.applyCurrencyColumns(subgrid_table_id, $scope.usdColsDtl, $scope.aedColsDtl);
             }
            
            }).error(function(dtlDataList) {
            });
         }
    }).jqGrid('setGridParam', { data : hdrData }).trigger("reloadGrid");

    $scope.applyCurrencyColumns('apAgewiseReportGrid', $scope.usdColsMain, $scope.aedColsMain);
}

    // ════════════════════════════════════════════════════════════════════
    // SUPPLIER SOA POPUP — opens modal with breakup + ageing
    // ════════════════════════════════════════════════════════════════════
    $scope.openSupplierBreakup = function(supplierCode, supplierName) {
        var asOnDate = $('#toDate').val();

        var payload = {
            companyCode  : $scope.apAgewise.companyCode,
            supplierCode : supplierCode,
            supplierName : supplierName,
            toDate       : asOnDate
        };

        $http.post('app/apAgewise/getSupplierSoaBreakup', payload).success(function(data) {
            if (data.success) {
                $scope.breakupSupplierCode     = supplierCode;
                $scope.breakupSupplierNameOnly = supplierName;
                $scope.breakupSupplierName     = supplierCode + ' - ' + supplierName;
                $scope.breakupAsOnDate         = asOnDate;
                var soaList = data.supplierSoaList || [];

                // Compute ageing days — same formula as the list page:
                //   age_in_days = asOnDate − invoiceDate   (applied to ALL rows)
                var asOnParts = asOnDate.split('/');
                var asOnObj   = new Date(asOnParts[2], asOnParts[1] - 1, asOnParts[0]);
                soaList.forEach(function(row) {
                    if (!row.invoiceDate) { row.ageingDays = 0; return; }
                    var dp  = row.invoiceDate.split('-');
                    var inv = new Date(dp[2], dp[1] - 1, dp[0]);
                    var diff = Math.floor((asOnObj - inv) / 86400000);
                    row.ageingDays = diff > 0 ? diff : 0;
                });

                $scope.supplierBreakupList     = soaList;
                $scope.supplierAgeingList      = data.ageingList      || [];

                $scope.supplierBreakupModal = $modal.open({
                    templateUrl : 'supplierBreakupModal',
                    scope       : $scope,
                    size        : 'lg',
                    windowClass : 'modal-xl',
                    backdrop    : 'static'
                });
            } else {
                logger.logError("No Records Found for this Supplier!");
            }
        }).error(function() {
            logger.logError("Error loading supplier SOA. Please try again.");
        });
    };

    $scope.closeSupplierBreakupModal = function() {
        if ($scope.supplierBreakupModal) {
            $scope.supplierBreakupModal.close();
        }
    };

    $scope.exportSupplierSoaBreakup = function() {
        var payload = {
            companyCode  : $scope.apAgewise.companyCode,
            supplierCode : $scope.breakupSupplierCode,
            supplierName : $scope.breakupSupplierNameOnly,
            toDate       : $scope.breakupAsOnDate
        };
        $http.post('app/apAgewise/exportSupplierSoaBreakup', payload)
            .success(function(data) {
                if (data.success) {
                    var link = document.getElementById('SupplierSOAExport');
                    link.href = 'filePath/SupplierSOA.xls';
                    link.click();
                } else {
                    logger.logError("Export Failed. Please Try Again!");
                }
            }).error(function() {
                logger.logError("Export Error. Please Try Again!");
            });
    };

    $scope.exportAPPayableAgewise=function(){
    	$scope.apAgewise.payexcheck=true;
        $scope.apAgewise.fromDate = $('#fromDate').val();
        $scope.apAgewise.toDate = $('#toDate').val();
        if($scope.apAgewise.toDate != '' && $scope.apAgewise.companyCode !='' ){
            $http.post('app/apAgewise/exportAPAgewiseExcel', $scope.apAgewise).success(function(data) {
                if(data.success){
                    $("#APPayableExport").bind('click', function() {
                    });
                    $('#APPayableExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                    $scope.apAgewise.payexcheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.apAgewise.payexcheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.apAgewise.payexcheck=false;
            });
        }else{
        	 if($scope.apAgewise.toDate =='' && $scope.apAgewise.companyCode =='')                    
                 logger.logError("Please select Company and valid to date");
             else if($scope.apAgewise.companyCode =='')
                 logger.logError("Please select Company");
             else if($scope.apAgewise.toDate == '')
                 logger.logError("Please select valid to date");
             $scope.apAgewise.paycheck=false;
        }
    }
    
    $scope.exportAPPayableAgewisenew=function(){
    	$scope.apAgewise.payexnewcheck=true;
        $scope.apAgewise.fromDate = $('#fromDate').val();
        $scope.apAgewise.toDate = $('#toDate').val();
        if($scope.apAgewise.toDate != '' && $scope.apAgewise.companyCode !='' ){
            $http.post('app/apAgewise/exportAPAgewiseExcelnew', $scope.apAgewise).success(function(data) {
                if(data.success){
                    $("#APPayableExportnew").bind('click', function() {
                    });
                    $('#APPayableExportnew').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                	$scope.apAgewise.payexnewcheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.apAgewise.payexnewcheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.apAgewise.payexnewcheck=false;
            });
        }else{
        	 if($scope.apAgewise.toDate =='' && $scope.apAgewise.companyCode =='')                    
                 logger.logError("Please select Company and valid to date");
             else if($scope.apAgewise.companyCode =='')
                 logger.logError("Please select Company");
             else if($scope.apAgewise.toDate == '')
                 logger.logError("Please select valid to date");
             $scope.apAgewise.paycheck=false;
        }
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
});