'use strict';
app.service('shareArAgeWiseObject',function(){
    var obj={};
    return{
        getObj:function(){
            return obj;
        },
        setObj:function(newObj){
            obj=newObj;
        }
    }
})
app.controller('receivableAgewiseCtrl', function($templateCache,shareArAgeWiseObject, $scope,$state, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter, utilsService) {
    
    $('#ar_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $scope.arAgewise = {
            companyCode:'C0001',
            fromDate:'',
            customerCode:'',
             paymentCenter : '',
             currency : 'USD'
    };

    // ── Currency filter (USD default / AED) — Format 1 only ───────────────────
    // The grid loads both currencies (recagw_soa_consolidated_aed returns the AED
    // columns = base * 3.6725); only the selected currency's columns stay visible.
    $scope.usdColsMain = ['balanceAmount','days0to15','days16to30','days31to45','days46to60','above60','above90','above100','above120','above180'];
    $scope.aedColsMain = ['balanceAmountAed','days0to15Aed','days16to30Aed','days31to45Aed','days46to60Aed','above60Aed','above90Aed','above100Aed','above120Aed','above180Aed'];
    // Breakup (detail sub-grid) uses a different set of bucket names
    $scope.usdColsDtl  = ['balanceAmount','below15Days','days30','days45','days45to60','days60andabove','days90andabove','days100andabove','days120andabove','above180days'];
    $scope.aedColsDtl  = ['balanceAmountAed','below15DaysAed','days30Aed','days45Aed','days45to60Aed','days60andaboveAed','days90andaboveAed','days100andaboveAed','days120andaboveAed','above180daysAed'];
    // Format 2 / Acct Manager main grids, and their breakup sub-grids
    $scope.usdColsFmt2    = ['balanceAmount','days0to30','days30to45','days45to60','above60'];
    $scope.aedColsFmt2    = ['balanceAmountAed','days0to30Aed','days30to45Aed','days45to60Aed','above60Aed'];
    $scope.usdColsFmt2Dtl = ['balanceAmount','days0to30','days30to45','days45to60','days60andabove'];
    $scope.aedColsFmt2Dtl = ['balanceAmountAed','days0to30Aed','days30to45Aed','days45to60Aed','days60andaboveAed'];

    $scope.applyCurrencyColumns = function(gridId, usdCols, aedCols) {
        var $grid = $('#' + gridId);
        if (!$grid.length || !$grid[0].grid) { return; }
        var isAed = ($scope.arAgewise.currency === 'AED');
        $grid.jqGrid('showCol', isAed ? aedCols : usdCols);
        $grid.jqGrid('hideCol', isAed ? usdCols : aedCols);
        // hideCol shrinks the grid to the remaining columns; re-fit to the container.
        var containerWidth = $grid.closest('.ui-jqgrid').parent().width();
        if (containerWidth > 0) {
            $grid.jqGrid('setGridWidth', containerWidth, true);
        }
    };

    $scope.onCurrencyChange = function() {
        if ($scope.isPrimary)   { $scope.applyCurrencyColumns('arAgewiseReportGrid', $scope.usdColsMain, $scope.aedColsMain); }
        if ($scope.isSecondary) { $scope.applyCurrencyColumns('arAgewiseReportSecondaryGrid', $scope.usdColsFmt2, $scope.aedColsFmt2); }
        if ($scope.isFormat3)   { $scope.applyCurrencyColumns('arAgewiseReportFormat3Grid', $scope.usdColsFmt2, $scope.aedColsFmt2); }
    };
    $http.post('app/dashboard/getUserObj').success(function(datas){
        $scope.userId = datas.userId;
        $scope.companyCode=datas.companyCode;
    }).error(function(datas) {
    });
  
    $http.get('app/payer/getListOfDropdowns').success(function(data) {
        if (data.success == true) {
            $scope.paymentCenterList = data.paymentCenterList;
            console.log( "$scope.paymentCenterList")
            console.log( $scope.paymentCenterList)
        }
    });

    // ── User Type: AGENT / PRINCIPAL / BOTH (same behaviour as SOA Customer) ──────────────────────────
    //   Agent logins (employee_master.sa_right='Y'): the single option Agent, locked to themselves; the
    //     server ignores anything sent and uses the login.
    //   Everyone else (principal finance users): all three. BOTH = everything (the existing report),
    //     PRINCIPAL = documents not created by an agent, AGENT = documents created by the chosen Agent
    //     Group's members (or by any agent when "All Agent Groups" is left).
    //   The Agent Group is sent as its id; the server turns it into the group's members.
    $scope.agentUi = { userType: 'BOTH', canSwitch: false, canEditGroups: false, ownName: '', group: '',
                       groups: [], agents: [], options: [] };
    $scope.syncAgentCode = function(){
        var ui = $scope.agentUi;
        $scope.arAgewise.userType   = ui.canSwitch ? ui.userType : '';
        $scope.arAgewise.agentGroup = (ui.canSwitch && ui.userType === 'AGENT') ? ui.group : '';
    };
    $scope.onUserTypeChange = function(){
        if($scope.agentUi.userType !== 'AGENT'){
            $scope.agentUi.group = '';
        }
        $scope.syncAgentCode();
    };
    // Names under the Agent Group drop-down: the members of the chosen group; for an agent login, themselves.
    $scope.agentMembersLabel = function(){
        var ui = $scope.agentUi;
        if(!ui.canSwitch){ return ui.ownName ? 'Showing: ' + ui.ownName : ''; }
        if(!ui.group){ return 'All agents'; }
        for(var i = 0; i < ui.groups.length; i++){
            if(ui.groups[i].id === ui.group){
                return ui.groups[i].members.map(function(m){ return m.text; }).join(', ');
            }
        }
        return '';
    };
    // ── Agent Group manager (principal finance users): create / delete a group, add / remove a member ──
    $scope.agentMgr = { group: '', newName: '', addEmp: '' };
    $scope.openAgentGroupManager = function(){
        $scope.agentMgr.group = $scope.agentUi.groups.length ? $scope.agentUi.groups[0].id : '';
        $scope.agentMgr.newName = '';
        $scope.agentMgr.addEmp = '';
        $scope.agentMgrModal = $modal.open({
            templateUrl : 'soaAgentGroupModal',
            scope       : $scope,
            backdrop    : 'static'
        });
    };
    $scope.closeAgentGroupManager = function(){
        if($scope.agentMgrModal){ $scope.agentMgrModal.close(); }
    };
    $scope.agentMgrSelected = function(){
        var gs = $scope.agentUi.groups;
        for(var i = 0; i < gs.length; i++){
            if(gs[i].id === $scope.agentMgr.group){ return gs[i]; }
        }
        return null;
    };
    $scope.agentMgrMembers = function(){
        var g = $scope.agentMgrSelected();
        return g ? g.members : [];
    };
    // active agents that are not in the selected group yet
    $scope.agentMgrCandidates = function(){
        var inGroup = {};
        $scope.agentMgrMembers().forEach(function(m){ inGroup[m.id] = true; });
        return $scope.agentUi.agents.filter(function(a){ return !inGroup[a.id]; });
    };
    $scope.agentMgrCall = function(body, okMessage){
        $http.post('app/receivable/updateSoaAgentGroup', body).success(function(r){
            if(!r.success){
                logger.logError(r.message || "Could not save the agent group");
                return;
            }
            $scope.agentUi.groups = r.agentGroups || [];
            // keep both drop-downs pointing at a group that still exists
            var ids = $scope.agentUi.groups.map(function(g){ return g.id; });
            if(ids.indexOf($scope.agentMgr.group) < 0){ $scope.agentMgr.group = ids.length ? ids[0] : ''; }
            if($scope.agentUi.group && ids.indexOf($scope.agentUi.group) < 0){ $scope.agentUi.group = ''; }
            $scope.agentMgr.addEmp = '';
            $scope.syncAgentCode();
            logger.logSuccess(okMessage);
        }).error(function(){
            logger.logError("Error Please Try Again");
        });
    };
    $scope.agentMgrAddGroup = function(){
        var name = ($scope.agentMgr.newName || '').trim();
        if(!name){ logger.logError("Enter a group name"); return; }
        $scope.agentMgrCall({ action: 'ADD_GROUP', groupName: name }, "Group added");
        $scope.agentMgr.newName = '';
    };
    $scope.agentMgrDeleteGroup = function(){
        var g = $scope.agentMgrSelected();
        if(!g){ return; }
        if(!window.confirm("Delete the group '" + g.text + "'? Its members stay as agents; only the group goes.")){ return; }
        $scope.agentMgrCall({ action: 'DELETE_GROUP', groupId: g.id }, "Group deleted");
    };
    $scope.agentMgrAddMember = function(){
        if(!$scope.agentMgr.group || !$scope.agentMgr.addEmp){ return; }
        $scope.agentMgrCall({ action: 'ADD_MEMBER', groupId: $scope.agentMgr.group, empId: $scope.agentMgr.addEmp }, "Agent added to the group");
    };
    $scope.agentMgrRemoveMember = function(m){
        $scope.agentMgrCall({ action: 'REMOVE_MEMBER', groupId: $scope.agentMgr.group, empId: m.id }, "Agent removed from the group");
    };
    // Same endpoints as SOA Customer: who the user is, which groups exist, and group maintenance
    $http.get('app/receivable/getSoaAgentContext').success(function(ctx){
        $scope.agentUi.canSwitch = !!ctx.canSwitch;
        $scope.agentUi.canEditGroups = !!ctx.canEditGroups;
        $scope.agentUi.options = ctx.userTypeOptions || [];
        $scope.agentUi.userType = ctx.userType;
        $scope.agentUi.groups = ctx.agentGroups || [];
        $scope.agentUi.agents = ctx.agentList || [];
        $scope.agentUi.group = ctx.agent ? ctx.agentGroup : '';
        if(ctx.agent){
            // the member list of the agent's own group holds their name
            var me = null;
            ($scope.agentUi.groups[0] ? $scope.agentUi.groups[0].members : []).forEach(function(m){ if(m.id === ctx.agentCode){ me = m.text; } });
            $scope.agentUi.ownName = me || ctx.agentCode;
        }
        $scope.syncAgentCode();
    }).error(function(){
        logger.logError("Error loading user type");
    });

    $scope.reset = function() {
        $scope.arAgewise = { currency: 'USD' };
        $scope.syncAgentCode();   // reset clears the filters, not who the user is or the chosen User Type
        $("#arAgewiseReportGrid").jqGrid('clearGridData');
    };
    $scope.receivableEntry=function(){

        $scope.arAgewise.fromDate = $('#fromDate').val();
        console.log("ssd")
        shareArAgeWiseObject.setObj($scope.arAgewise);
       debugger
       if($scope.arAgewise.companyCode == ''){
            logger.logError('Please select the company. ')
        }else if($scope.arAgewise.fromDate ==''){
            logger.logError('Please select date. ')
        }else{
        $state.go('app.reports.finance.receivableAgewise-entry');
        }
    }
    
 /*   $http.get('app/commonUtility/getCompanyList').success(function(datas) {
        $scope.companyList = datas;
        }).error(function(datas) {
    });*/
    
    
    $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
        debugger;           
        $scope.companyList = datas;           
        }).error(function(datas) {
    });
    
    $scope.isPrimary=false;
    $scope.isSecondary =false;
    $scope.isFormat3 =false;
    $scope.viewARReceivableAgewise=function(){
        $scope.isPrimary=true;
        $scope.isSecondary =false;
        $scope.isFormat3 =false;
        $scope.arAgewise.fromDate = $('#fromDate').val();
        if($scope.arAgewise.fromDate != '' ){
            console.log("$scope.arAgewise")
            console.log($scope.arAgewise)
            $http.post('app/arAgewise/getArAgewiseHdr', $scope.arAgewise).success(function(data) {
                if(data.success){
                    debugger;
                    console.log(data.lReceivableAgewiseHdrList);
                    $("#arAgewiseReportGrid").jqGrid('clearGridData'); 
                    $("#arAgewiseReportSecondaryGrid").jqGrid('clearGridData');
                    console.log("data.lReceivableAgewiseHdrList")
                    console.log(data.lReceivableAgewiseHdrList)
          
                    $scope.populateARReceivableAgewiseGrid(data.lReceivableAgewiseHdrList);
                }else{
                    logger.logError("No data found");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
                logger.logError("Please select valid date");
        }
    }
    
    $scope.viewARReceivableAgewiseSecondary=function(){
        $scope.isPrimary=false;
        $scope.isSecondary =true;
        $scope.isFormat3 =false;
        $scope.arAgewise.fromDate = $('#fromDate').val();
        if($scope.arAgewise.fromDate != '' ){
            $http.post('app/arAgewise/getArAgewiseHdr', $scope.arAgewise).success(function(data) {
                if(data.success){
                    debugger;
                    console.log(data.lReceivableAgewiseHdrList);
                    $("#arAgewiseReportGrid").jqGrid('clearGridData'); 
                    $("#arAgewiseReportSecondaryGrid").jqGrid('clearGridData'); 
                    $scope.populateARReceivableAgewiseGridSecondary(data.lReceivableAgewiseHdrList);
                    $scope.applyCurrencyColumns('arAgewiseReportSecondaryGrid', $scope.usdColsFmt2, $scope.aedColsFmt2);
                }else{
                    logger.logError("No data found");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
                logger.logError("Please select valid date");
        }
    }
    
    $scope.viewARReceivableAgewiseFormat3=function(){
        $scope.isPrimary=false;
        $scope.isSecondary =false;
        $scope.isFormat3 =true;
        $scope.arAgewise.fromDate = $('#fromDate').val();
        if($scope.arAgewise.fromDate != '' ){
            $http.post('app/arAgewise/getArAgewiseHdr', $scope.arAgewise).success(function(data) {
                if(data.success){
                    debugger;
                    console.log(data.lReceivableAgewiseHdrList);
                    $("#arAgewiseReportGrid").jqGrid('clearGridData'); 
                    $("#arAgewiseReportSecondaryGrid").jqGrid('clearGridData'); 
                    $("#arAgewiseReportFomrat3Grid").jqGrid('clearGridData'); 
                    $scope.populateARReceivableAgewiseGridFormat3(data.lReceivableAgewiseHdrList);
                    $scope.applyCurrencyColumns('arAgewiseReportFormat3Grid', $scope.usdColsFmt2, $scope.aedColsFmt2);
                }else{
                    logger.logError("No data found");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
                logger.logError("Please select valid date");
        }
    }
    $scope.exportARReceivableAgewise=function(){
        debugger;
        $scope.arAgewise.fromDate = $('#fromDate').val();
        if($scope.arAgewise.fromDate != '' ){
            $http.post('app/arAgewise/exportARAgewiseExcel', $scope.arAgewise).success(function(data) {
                if(data.success){
                    debugger;
                    $("#ARReceivableExport").bind('click', function() {
                    });
                    $('#ARReceivableExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
                logger.logError("Please select valid date");
        }
    }
    
    $scope.exportARReceivableAgewiseSecondary=function(){
        debugger;
        $scope.arAgewise.fromDate = $('#fromDate').val();
        if($scope.arAgewise.fromDate != '' ){
            $http.post('app/arAgewise/exportARReceivableAgewiseSecondary', $scope.arAgewise).success(function(data) {
                if(data.success){
                    debugger;
                    $("#ARReceivableExport").bind('click', function() {
                    });
                    $('#ARReceivableExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
                logger.logError("Please select valid date");
        }
    }
    
    $scope.exportARReceivableAgewiseFormat3=function(){
        debugger;
        $scope.arAgewise.fromDate = $('#fromDate').val();
        if($scope.arAgewise.fromDate != '' ){
            $http.post('app/arAgewise/exportARReceivableAgewiseFormat3', $scope.arAgewise).success(function(data) {
                if(data.success){
                    debugger;
                    $("#ARReceivableExport").bind('click', function() {
                    });
                    $('#ARReceivableExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
                logger.logError("Please select valid date");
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

    // ── Payer Breakdown Popup ─────────────────────────────────────────────────
    $scope.openPayerBreakup = function(payerCode, payerName) {
        var asOnDate = $('#fromDate').val();

        var payload = {
            companyCode   : $scope.arAgewise.companyCode,
            payerCode     : payerCode,
            fromDate      : asOnDate,
            paymentCenter : $scope.arAgewise.paymentCenter
        };

        $http.post('app/arAgewise/getPayerSoaBreakup', payload)
            .success(function(data) {
                if (data.success) {
                    $scope.breakupPayerCode     = payerCode;
                    $scope.breakupPayerNameOnly = payerName;
                    $scope.breakupPayerName     = payerCode + ' - ' + payerName;
                    $scope.breakupAsOnDate   = asOnDate;

                    // ── Visual grouping: assign groupIndex + groupCount ──────────────
                    // The DB function blanks receiptVoucherNo for rows 2..N of a group
                    // (only row 1 of each receipt group has the voucher no).
                    // Rule:
                    //   - receiptVoucherNo non-empty  → first row of a NEW receipt group
                    //   - receiptVoucherNo empty AND receiptAmt > 0  → continuation of same group
                    //   - receiptVoucherNo empty AND receiptAmt == 0 → standalone (no receipt)
                    var soaList    = data.payerSoaList || [];

                    // ── Ageing days: invoiceDate (DD-MM-YYYY) → asOnDate (DD/MM/YYYY) ──
                    var asOnParts = asOnDate.split('/');
                    var asOnObj   = new Date(asOnParts[2], asOnParts[1] - 1, asOnParts[0]);
                    soaList.forEach(function(row) {
                        row.jobNo = '';   // placeholder — wire to real field when available
                        if (row.invoiceDate) {
                            var dp  = row.invoiceDate.split('-');
                            var inv = new Date(dp[2], dp[1] - 1, dp[0]);
                            var diff = Math.floor((asOnObj - inv) / 86400000);
                            row.ageingDays = diff > 0 ? diff : 0;
                        } else {
                            row.ageingDays = 0;
                        }
                    });

                    var gIdx       = 0;
                    var groupSizes = {};
                    soaList.forEach(function(row) {
                        var isNewGroup = row.receiptVoucherNo           // starts a receipt group
                                     || (!row.receiptVoucherNo && !row.receiptAmt); // standalone
                        if (isNewGroup) { gIdx++; }
                        row.groupIndex = gIdx;
                        groupSizes[gIdx] = (groupSizes[gIdx] || 0) + 1;
                    });
                    // Second pass: stamp groupCount so template can show badge
                    soaList.forEach(function(row) {
                        row.groupCount = groupSizes[row.groupIndex] || 1;
                    });
                    $scope.payerBreakupList  = soaList;
                    $scope.payerAgeingList   = data.ageingList;      // ageing buckets row

                    $scope.payerBreakupModal = $modal.open({
                        templateUrl : 'payerBreakupModal',
                        scope       : $scope,
                        size        : 'lg',
                        windowClass : 'modal-xl',
                        backdrop    : 'static'
                    });
                } else {
                    logger.logError("No Records Found for this Payer!");
                }
            }).error(function() {
                logger.logError("Error Please Try Again");
            });
    };

    $scope.closeBreakupModal = function() {
        if ($scope.payerBreakupModal) {
            $scope.payerBreakupModal.close();
        }
    };

    $scope.exportPayerSoaBreakup = function() {
        var payload = {
            companyCode   : $scope.arAgewise.companyCode,
            payerCode     : $scope.breakupPayerCode,
            payerName     : $scope.breakupPayerNameOnly,
            fromDate      : $scope.breakupAsOnDate,
            paymentCenter : $scope.arAgewise.paymentCenter
        };
        $http.post('app/arAgewise/exportPayerSoaBreakup', payload)
            .success(function(data) {
                if (data.success) {
                    var link = document.getElementById('PayerSOAExport');
                    link.href = 'filePath/PayerSOA.xls';
                    link.click();
                } else {
                    logger.logError("Export Failed. Please Try Again!");
                }
            }).error(function() {
                logger.logError("Export Error. Please Try Again!");
            });
    };

    function num(val) {
        return isNaN(parseFloat(val)) ? 0 : parseFloat(val);
    }

    $scope.populateARReceivableAgewiseGrid = function(hdrData){
        debugger;
        var data=[];
        $("#arAgewiseReportGrid").jqGrid({
            data: hdrData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowNum: 150,
            rowList: [50, 100, 150, 300, 500, "1000000:All"],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Payer Code', 'Payer Name',
                'Balance Amount','Balance Amount AED',
                '0 -15 Days','0 -15 Days AED',
                '16-30 Days','16-30 Days AED',
                '31-45 Days','31-45 Days AED',
                '46 - 60 Days','46 - 60 Days AED',
                'Above 60 Days','Above 60 Days AED',
                'Above 90 Days','Above 90 Days AED',
                'Above 100 days','Above 100 days AED',
                'Above 120 days','Above 120 days AED',
                'Above 180 Days','Above 180 Days AED',
                'Country' ],
            colModel:[
                {name:'customerCode',index:'customerCode', width:80, align:"left",searchoptions:{sopt:['cn']},
                    formatter: function(cellval, opts, rowObject) {
                        var name = (rowObject.customerName || '').replace(/'/g, "\\'");
                        return '<a href="javascript:void(0)" onclick="angular.element(document.getElementById(\'arAgewiseReportGrid\')).scope().openPayerBreakup(\'' + cellval + '\',\'' + name + '\')" style="color:#337ab7;text-decoration:underline;cursor:pointer;">' + cellval + '</a>';
                    }
                },
                {name:'customerName',index:'customerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                {name:'balanceAmount',index:'balanceAmount', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'balanceAmountAed',index:'balanceAmountAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days0to15', index:'days0to15', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days0to15Aed', index:'days0to15Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days16to30',index:'days16to30',width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days16to30Aed',index:'days16to30Aed',width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days31to45',index:'days31to45',width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days31to45Aed',index:'days31to45Aed',width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days46to60',index:'days46to60',width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days46to60Aed',index:'days46to60Aed',width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above60',   index:'above60',  width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above60Aed', index:'above60Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above90',   index:'above90',  width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above90Aed', index:'above90Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above100',  index:'above100', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above100Aed', index:'above100Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above120', index:'above120', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above120Aed', index:'above120Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above180', index:'above180', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above180Aed', index:'above180Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'location',index:'location', width:80, align:"left",searchoptions:{sopt:['cn']}},

                ],

            pager: "#arAgewiseReportGridPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            footerrow: true,
            loadComplete: function () {
                var balanceAmount=0,days0to15=0,days16to30=0,days31to45=0,days46to60=0,
                above60=0,above90=0,above100=0,above120=0,above180=0;
                var balanceAmountAed=0,days0to15Aed=0,days16to30Aed=0,days31to45Aed=0,days46to60Aed=0,
                above60Aed=0,above90Aed=0,above100Aed=0,above120Aed=0,above180Aed=0;
               var rows= jQuery("#arAgewiseReportGrid").jqGrid('getRowData');
               for(var i=0;i<rows.length;i++){
                  var row=rows[i];
                  balanceAmount += Number(row['balanceAmount']);
                  days0to15  += Number(row['days0to15']);
                  days16to30 += Number(row['days16to30']);
                  days31to45 += Number(row['days31to45']);
                  days46to60 += Number(row['days46to60']);
                  above60    += Number(row['above60']);
                  above90    += Number(row['above90']);
                  above100   += Number(row['above100']);
                  above120   += Number(row['above120']);
                  above180   += Number(row['above180']);
                  balanceAmountAed += Number(row['balanceAmountAed']);
                  days0to15Aed  += Number(row['days0to15Aed']);
                  days16to30Aed += Number(row['days16to30Aed']);
                  days31to45Aed += Number(row['days31to45Aed']);
                  days46to60Aed += Number(row['days46to60Aed']);
                  above60Aed    += Number(row['above60Aed']);
                  above90Aed    += Number(row['above90Aed']);
                  above100Aed   += Number(row['above100Aed']);
                  above120Aed   += Number(row['above120Aed']);
                  above180Aed   += Number(row['above180Aed']);
              }
               $(this).jqGrid('footerData','set',{ customerName:'Total', balanceAmount:balanceAmount.toFixed(2),
                  days0to15:days0to15.toFixed(2), days16to30:days16to30.toFixed(2),
                  days31to45:days31to45.toFixed(2), days46to60:days46to60.toFixed(2),
                  above60:above60.toFixed(2), above90:above90.toFixed(2),
                  above100:above100.toFixed(2), above120:above120.toFixed(2),
                  above180:above180.toFixed(2),
                  balanceAmountAed:balanceAmountAed.toFixed(2),
                  days0to15Aed:days0to15Aed.toFixed(2), days16to30Aed:days16to30Aed.toFixed(2),
                  days31to45Aed:days31to45Aed.toFixed(2), days46to60Aed:days46to60Aed.toFixed(2),
                  above60Aed:above60Aed.toFixed(2), above90Aed:above90Aed.toFixed(2),
                  above100Aed:above100Aed.toFixed(2), above120Aed:above120Aed.toFixed(2),
                  above180Aed:above180Aed.toFixed(2) });

           },

           gridComplete: function() {
                  var $grid = $('#arAgewiseReportGrid');
                  /*var credit = $grid.jqGrid('getCol', 'credit', false, 'sum');
                  var debit = $grid.jqGrid('getCol', 'debit', false, 'sum');*/
                  var balanceAmount = $grid.jqGrid('getCol', 'balanceAmount', false, 'sum');
                  var days0to15 = $grid.jqGrid('getCol', 'days0to15', false, 'sum');
                  var days16to30 = $grid.jqGrid('getCol', 'days16to30', false, 'sum');
                  var days31to45 = $grid.jqGrid('getCol', 'days31to45', false, 'sum');
                  var days46to60 = $grid.jqGrid('getCol', 'days46to60', false, 'sum');
                  var above60 = $grid.jqGrid('getCol', 'above60', false, 'sum');

                  var above90 = $grid.jqGrid('getCol', 'above90', false, 'sum');
                  var above100 = $grid.jqGrid('getCol', 'above100', false, 'sum');
                  var above120 = $grid.jqGrid('getCol', 'above120', false, 'sum');
                  var above180 = $grid.jqGrid('getCol', 'above180', false, 'sum');

                  var balanceAmountAed = $grid.jqGrid('getCol', 'balanceAmountAed', false, 'sum');
                  var days0to15Aed = $grid.jqGrid('getCol', 'days0to15Aed', false, 'sum');
                  var days16to30Aed = $grid.jqGrid('getCol', 'days16to30Aed', false, 'sum');
                  var days31to45Aed = $grid.jqGrid('getCol', 'days31to45Aed', false, 'sum');
                  var days46to60Aed = $grid.jqGrid('getCol', 'days46to60Aed', false, 'sum');
                  var above60Aed = $grid.jqGrid('getCol', 'above60Aed', false, 'sum');
                  var above90Aed = $grid.jqGrid('getCol', 'above90Aed', false, 'sum');
                  var above100Aed = $grid.jqGrid('getCol', 'above100Aed', false, 'sum');
                  var above120Aed = $grid.jqGrid('getCol', 'above120Aed', false, 'sum');
                  var above180Aed = $grid.jqGrid('getCol', 'above180Aed', false, 'sum');

                  $(this).jqGrid('footerData','set',{ groupHeadName:'Total',balanceAmount:balanceAmount,days0to15:days0to15,
                      days16to30:days16to30,days31to45:days31to45,days46to60:days46to60,above60:above60,above90:above90,
                      above100:above100,above120:above120,above180:above180,
                      balanceAmountAed:balanceAmountAed,days0to15Aed:days0to15Aed,
                      days16to30Aed:days16to30Aed,days31to45Aed:days31to45Aed,days46to60Aed:days46to60Aed,above60Aed:above60Aed,above90Aed:above90Aed,
                      above100Aed:above100Aed,above120Aed:above120Aed,above180Aed:above180Aed});
              },
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rawRow  = jQuery('#arAgewiseReportGrid').jqGrid('getLocalRow', row_id);
                var rowData = jQuery('#arAgewiseReportGrid').jqGrid('getRowData',  row_id);
                $scope.arAgewise.customerCode = rawRow ? rawRow.customerCode
                                              : $(rowData.customerCode).text();

                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/arAgewise/getArAgewiseDtl',$scope.arAgewise).success(function(data) {
                 if(data.success){
                     debugger;
                     var dtlDataList =data.lReceivableAgewiseDtlList;
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: dtlDataList,
                     colNames : [ 'Invoice No', 'Invoice Date',
                               'Balance Amount','Balance Amount AED',
                               '0 -15 Days','0 -15 Days AED',
                               '16-30 Days','16-30 Days AED',
                               '31-45 Days','31-45 Days AED',
                               '46 - 60 Days','46 - 60 Days AED',
                               'Above 60 Days','Above 60 Days AED',
                               'Above 90 Days','Above 90 Days AED',
                               'Above 100 days','Above 100 days AED',
                               'Above 120 days','Above 120 days AED',
                               'Above 180 Days','Above 180 Days AED','Agent'],
                     colModel:[
                               {name:'invoiceNo',index:'invoiceNo', width:80, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},
                               {name:'invoiceDate',index:'invoiceDate', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                               {name:'balanceAmount',index:'balanceAmount', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'balanceAmountAed',index:'balanceAmountAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'below15Days',index:'below15Days', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'below15DaysAed',index:'below15DaysAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days30',index:'days30', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days30Aed',index:'days30Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days45',index:'days45', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days45Aed',index:'days45Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days45to60',index:'days45to60', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days45to60Aed',index:'days45to60Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days60andabove',index:'days60andabove', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days60andaboveAed',index:'days60andaboveAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days90andabove',index:'days90andabove', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days90andaboveAed',index:'days90andaboveAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days100andabove',index:'days100andabove', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days100andaboveAed',index:'days100andaboveAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days120andabove',index:'days120andabove', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days120andaboveAed',index:'days120andaboveAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'above180days',index:'above180days', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'above180daysAed',index:'above180daysAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'agentName',index:'agentName', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                        ],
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
        $("#arAgewiseReportGrid").jqGrid('navGrid',"#arAgewiseReportGridPage",{edit:false,search:false,refresh:false,add:false,del:false});
        $scope.applyCurrencyColumns('arAgewiseReportGrid', $scope.usdColsMain, $scope.aedColsMain);
    }

 /*   $scope.populateARReceivableAgewiseGrid = function(hdrData){
        debugger;
        var data=[];
        $("#arAgewiseReportGrid").jqGrid({
            data: hdrData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowNum: 150,
            rowList: [50, 100, 150, 300, 500, "1000000:All"],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames: ['Payer Code','Payer Name','Balance Amount','Balance Amount AED','0 -15 Days','0 -15 Days AED','16-30 Days','16-30 Days AED','31-45 Days','31-45 Days AED','46-60 Days','46-60 Days AED','Above 60 Days','Above 60 Days AED','Above 90 Days','Above 90 Days AED','Above 100 Days','Above 100 Days AED','Above 120 Days','Above 120 Days AED','Above 180 Days','Above 180 Days AED','Country'],
            colModel: [
            	{name:'customerCode',index:'customerCode',width:80,align:"left",searchoptions:{sopt:['cn']}},
            	{name:'customerName',index:'customerName',width:200,align:"left",searchoptions:{sopt:['cn']}},
            	{name:'balanceAmount',index:'balanceAmount',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'balanceAmountAed',index:'balanceAmountAed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'days0to15',index:'days0to15',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'days0to15Aed',index:'days0to15Aed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'days16to30',index:'days16to30',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'days16to30Aed',index:'days16to30Aed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'days31to45',index:'days31to45',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'days31to45Aed',index:'days31to45Aed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'days46to60',index:'days46to60',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'days46to60Aed',index:'days46to60Aed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'above60',index:'above60',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'above60Aed',index:'above60Aed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'above90',index:'above90',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'above90Aed',index:'above90Aed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'above100',index:'above100',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'above100Aed',index:'above100Aed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'above120',index:'above120',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'above120Aed',index:'above120Aed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'above180',index:'above180',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'above180Aed',index:'above180Aed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
            	{name:'location',index:'location',width:80,align:"left",searchoptions:{sopt:['cn']}}
            	],
                
            pager: "#arAgewiseReportGridPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            footerrow: true,
            loadComplete: function () {
                var balanceAmount=0,balanceAmountAed=0,days0to15 = 0,days0to15Aed = 0,days16to30=0,days16to30Aed=0,days31to45=0,days31to45Aed=0,days46to60=0,days46to60Aed=0, above60=0,above60Aed=0,
                above90=0,above90Aed=0, above100=0,above100Aed=0,above120=0,above120Aed=0,above180=0,above180Aed=0;
                var rows = jQuery("#arAgewiseReportGrid").jqGrid('getRowData');

                for (var i = 0; i < rows.length; i++) {
                    var row = rows[i];

                    balanceAmount     += num(row.balanceAmount);
                    balanceAmountAed  += num(row.balanceAmountAed);

                    days0to15         += num(row.days0to15);
                    days0to15Aed      += num(row.days0to15Aed);

                    days16to30        += num(row.days16to30);
                    days16to30Aed     += num(row.days16to30Aed);

                    days31to45        += num(row.days31to45);
                    days31to45Aed     += num(row.days31to45Aed);

                    days46to60        += num(row.days46to60);
                    days46to60Aed     += num(row.days46to60Aed);

                    above60           += num(row.above60);
                    above60Aed        += num(row.above60Aed);

                    above90           += num(row.above90);
                    above90Aed        += num(row.above90Aed);

                    above100          += num(row.above100);
                    above100Aed       += num(row.above100Aed);

                    above120          += num(row.above120);
                    above120Aed       += num(row.above120Aed);

                    above180          += num(row.above180);
                    above180Aed       += num(row.above180Aed);
                }


           
                $(this).jqGrid('footerData','set',{
                    customerName : 'Total',

                    balanceAmount        : balanceAmount.toFixed(2),
                    balanceAmountAed     : balanceAmountAed.toFixed(2),

                    days0to15            : days0to15.toFixed(2),
                    days0to15Aed         : days0to15Aed.toFixed(2),

                    days16to30           : days16to30.toFixed(2),
                    days16to30Aed        : days16to30Aed.toFixed(2),

                    days31to45           : days31to45.toFixed(2),
                    days31to45Aed        : days31to45Aed.toFixed(2),

                    days46to60           : days46to60.toFixed(2),
                    days46to60Aed        : days46to60Aed.toFixed(2),

                    above60              : above60.toFixed(2),
                    above60Aed           : above60Aed.toFixed(2),

                    above90              : above90.toFixed(2),
                    above90Aed           : above90Aed.toFixed(2),

                    above100             : above100.toFixed(2),
                    above100Aed          : above100Aed.toFixed(2),

                    above120             : above120.toFixed(2),
                    above120Aed          : above120Aed.toFixed(2),

                    above180             : above180.toFixed(2),
                    above180Aed          : above180Aed.toFixed(2)
                });

               
           },

           gridComplete: function () {
        	    var $grid = $('#arAgewiseReportGrid');

        	    var balanceAmount        = $grid.jqGrid('getCol','balanceAmount',false,'sum');
        	    var balanceAmountAed     = $grid.jqGrid('getCol','balanceAmountAed',false,'sum');

        	    var days0to15            = $grid.jqGrid('getCol','days0to15',false,'sum');
        	    var days0to15Aed         = $grid.jqGrid('getCol','days0to15Aed',false,'sum');

        	    var days16to30           = $grid.jqGrid('getCol','days16to30',false,'sum');
        	    var days16to30Aed        = $grid.jqGrid('getCol','days16to30Aed',false,'sum');

        	    var days31to45           = $grid.jqGrid('getCol','days31to45',false,'sum');
        	    var days31to45Aed        = $grid.jqGrid('getCol','days31to45Aed',false,'sum');

        	    var days46to60           = $grid.jqGrid('getCol','days46to60',false,'sum');
        	    var days46to60Aed        = $grid.jqGrid('getCol','days46to60Aed',false,'sum');

        	    var above60              = $grid.jqGrid('getCol','above60',false,'sum');
        	    var above60Aed           = $grid.jqGrid('getCol','above60Aed',false,'sum');

        	    var above90              = $grid.jqGrid('getCol','above90',false,'sum');
        	    var above90Aed           = $grid.jqGrid('getCol','above90Aed',false,'sum');

        	    var above100             = $grid.jqGrid('getCol','above100',false,'sum');
        	    var above100Aed          = $grid.jqGrid('getCol','above100Aed',false,'sum');

        	    var above120             = $grid.jqGrid('getCol','above120',false,'sum');
        	    var above120Aed          = $grid.jqGrid('getCol','above120Aed',false,'sum');

        	    var above180             = $grid.jqGrid('getCol','above180',false,'sum');
        	    var above180Aed          = $grid.jqGrid('getCol','above180Aed',false,'sum');

        	    $grid.jqGrid('footerData','set',{
        	        customerName:'Total',

        	        balanceAmount:balanceAmount.toFixed(2),
        	        balanceAmountAed:balanceAmountAed.toFixed(2),

        	        days0to15:days0to15.toFixed(2),
        	        days0to15Aed:days0to15Aed.toFixed(2),

        	        days16to30:days16to30.toFixed(2),
        	        days16to30Aed:days16to30Aed.toFixed(2),

        	        days31to45:days31to45.toFixed(2),
        	        days31to45Aed:days31to45Aed.toFixed(2),

        	        days46to60:days46to60.toFixed(2),
        	        days46to60Aed:days46to60Aed.toFixed(2),

        	        above60:above60.toFixed(2),
        	        above60Aed:above60Aed.toFixed(2),

        	        above90:above90.toFixed(2),
        	        above90Aed:above90Aed.toFixed(2),

        	        above100:above100.toFixed(2),
        	        above100Aed:above100Aed.toFixed(2),

        	        above120:above120.toFixed(2),
        	        above120Aed:above120Aed.toFixed(2),

        	        above180:above180.toFixed(2),
        	        above180Aed:above180Aed.toFixed(2)
        	    });
        	},
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#arAgewiseReportGrid').jqGrid ('getRowData', row_id);
                $scope.arAgewise.customerCode =rowData.customerCode;
                    
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/arAgewise/getArAgewiseDtl',$scope.arAgewise).success(function(data) {
                 if(data.success){
                     debugger;
                     var dtlDataList =data.lReceivableAgewiseDtlList;
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: dtlDataList,
                     colNames: ['Invoice No','Invoice Date','Balance Amount','Balance Amount AED','0 -15 Days','0 -15 Days AED','16-30 Days','16-30 Days AED','31-45 Days','31-45 Days AED','46-60 Days','46-60 Days AED','Above 60 Days','Above 60 Days AED','Above 90 Days','Above 90 Days AED','Above 100 Days','Above 100 Days AED','Above 120 Days','Above 120 Days AED','Above 180 Days','Above 180 Days AED'],
                     colModel: [
                    	 {name:'invoiceNo',index:'invoiceNo',width:80,align:"left",searchoptions:{sopt:['cn']}},
                    	 {name:'invoiceDate',index:'invoiceDate',width:80,align:"left",searchoptions:{sopt:['cn']}},

                    	 {name:'balanceAmount',index:'balanceAmount',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
                    	 {name:'balanceAmountAed',index:'balanceAmountAed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                    	 {name:'below15Days',index:'below15Days',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
                    	 {name:'below15DaysAed',index:'below15DaysAed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                    	 {name:'days30',index:'days30',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
                    	 {name:'days30Aed',index:'days30Aed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                    	 {name:'days45',index:'days45',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
                    	 {name:'days45Aed',index:'days45Aed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                    	 {name:'days45to60',index:'days45to60',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
                    	 {name:'days45to60Aed',index:'days45to60Aed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                    	 {name:'days60andabove',index:'days60andabove',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
                    	 {name:'days60andaboveAed',index:'days60andaboveAed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                    	 {name:'days90andabove',index:'days90andabove',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
                    	 {name:'days90andaboveAed',index:'days90andaboveAed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                    	 {name:'days100andabove',index:'days100andabove',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
                    	 {name:'days100andaboveAed',index:'days100andaboveAed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                    	 {name:'days120andabove',index:'days120andabove',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
                    	 {name:'days120andaboveAed',index:'days120andaboveAed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},

                    	 {name:'above180days',index:'above180days',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}},
                    	 {name:'above180daysAed',index:'above180daysAed',width:60,align:"right",formatter:'currency',formatoptions:{decimalSeparator:".",thousandsSeparator:",",decimalPlaces:2}}
                    	 ],
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc",
                     // transaction level
                     subGrid: false,
                     }).jqGrid('setGridParam', { data : dtlDataList }).trigger("reloadGrid");
                 }
                
                }).error(function(dtlDataList) {
                });
             }
        }).jqGrid('setGridParam', { data : hdrData }).trigger("reloadGrid");
        $("#arAgewiseReportGrid").jqGrid('navGrid',"#arAgewiseReportGridPage",{edit:false,search:false,refresh:false,add:false,del:false});
    }*/
    
    $scope.populateARReceivableAgewiseGridSecondary = function(hdrData){
        debugger;
        var data=[];
        $("#arAgewiseReportSecondaryGrid").jqGrid({
            data: hdrData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowNum: 150,
            rowList: [50, 100, 150, 300, 500, "1000000:All"],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Payer Code', 'Payer Name',
                'Balance Amount','Balance Amount AED',
                '0 - 30 Days','0 - 30 Days AED',
                '30 - 45 Days','30 - 45 Days AED',
                '45 - 60 Days','45 - 60 Days AED',
                'Above 60 days','Above 60 days AED',
                'Location' ],
            colModel:[
                {name:'customerCode',index:'customerCode', width:80, align:"left",searchoptions:{sopt:['cn']}},
                {name:'customerName',index:'customerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                {name:'balanceAmount',index:'balanceAmount', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'balanceAmountAed',index:'balanceAmountAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days0to30',index:'days0to30', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days0to30Aed',index:'days0to30Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days30to45',index:'days30to45', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days30to45Aed',index:'days30to45Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days45to60',index:'days45to60', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days45to60Aed',index:'days45to60Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above60',index:'above60', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above60Aed',index:'above60Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'location',index:'location', width:80, align:"left",searchoptions:{sopt:['cn']}},
                ],
            pager: "#arAgewiseReportSecondaryGridPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
           footerrow: true,
           loadComplete: function () {
               var balanceAmount=0,days0to30 = 0,days30to45=0,days45to60=0,above60=0;
               var balanceAmountAed=0,days0to30Aed=0,days30to45Aed=0,days45to60Aed=0,above60Aed=0;
              var rows= jQuery("#arAgewiseReportSecondaryGrid").jqGrid('getRowData');
              for(var i=0;i<rows.length;i++){
                 var row=rows[i];
                 balanceAmount += Number(row['balanceAmount']);
                 days0to30 += Number(row['days0to30']);
                 days30to45 += Number(row['days30to45']);
                 days45to60 += Number(row['days45to60']);
                 above60 += Number(row['above60']);
                 balanceAmountAed += Number(row['balanceAmountAed']);
                 days0to30Aed += Number(row['days0to30Aed']);
                 days30to45Aed += Number(row['days30to45Aed']);
                 days45to60Aed += Number(row['days45to60Aed']);
                 above60Aed += Number(row['above60Aed']);
             }
              $(this).jqGrid('footerData','set',{ customerName:'Total',
                  balanceAmount:balanceAmount.toFixed(2), days0to30:days0to30.toFixed(2),
                  days30to45:days30to45.toFixed(2), days45to60:days45to60.toFixed(2), above60:above60.toFixed(2),
                  balanceAmountAed:balanceAmountAed.toFixed(2), days0to30Aed:days0to30Aed.toFixed(2),
                  days30to45Aed:days30to45Aed.toFixed(2), days45to60Aed:days45to60Aed.toFixed(2), above60Aed:above60Aed.toFixed(2) });
          },

          gridComplete: function() {
                 var $grid = $('#arAgewiseReportSecondaryGrid');
                 var balance = $grid.jqGrid('getCol', 'balanceAmount', false, 'sum');
                 var days0to30 = $grid.jqGrid('getCol', 'days0to30', false, 'sum');
                 var days30to45 = $grid.jqGrid('getCol', 'days30to45', false, 'sum');
                 var days45to60 = $grid.jqGrid('getCol', 'days45to60', false, 'sum');
                 var above60 = $grid.jqGrid('getCol', 'above60', false, 'sum');
                 var balanceAed = $grid.jqGrid('getCol', 'balanceAmountAed', false, 'sum');
                 var days0to30Aed = $grid.jqGrid('getCol', 'days0to30Aed', false, 'sum');
                 var days30to45Aed = $grid.jqGrid('getCol', 'days30to45Aed', false, 'sum');
                 var days45to60Aed = $grid.jqGrid('getCol', 'days45to60Aed', false, 'sum');
                 var above60Aed = $grid.jqGrid('getCol', 'above60Aed', false, 'sum');
                 $(this).jqGrid('footerData','set',{ groupHeadName:'Total',balanceAmount:balance,days0to30:days0to30,
                     days30to45:days30to45,days45to60:days45to60,above60:above60,
                     balanceAmountAed:balanceAed,days0to30Aed:days0to30Aed,days30to45Aed:days30to45Aed,
                     days45to60Aed:days45to60Aed,above60Aed:above60Aed});
             },
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#arAgewiseReportSecondaryGrid').jqGrid ('getRowData', row_id);
                $scope.arAgewise.customerCode =rowData.customerCode;
                    
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/arAgewise/getArAgewiseDtl',$scope.arAgewise).success(function(data) {
                 if(data.success){
                     debugger;
                     var dtlDataList =data.lReceivableAgewiseDtlList;
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: dtlDataList,
                     colNames : [ 'Invoice No', 'Invoice Date',
                               'Balance Amount','Balance Amount AED',
                               '0 - 30 Days','0 - 30 Days AED',
                               '30 - 45 Days','30 - 45 Days AED',
                               '45 - 60 Days','45 - 60 Days AED',
                               'Above 60 days','Above 60 days AED' ,'Agent'],
                     colModel:[
                               {name:'invoiceNo',index:'invoiceNo', width:80, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},
                               {name:'invoiceDate',index:'invoiceDate', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                               {name:'balanceAmount',index:'balanceAmount', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'balanceAmountAed',index:'balanceAmountAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days0to30',index:'days0to30', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days0to30Aed',index:'days0to30Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days30to45',index:'days30to45', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days30to45Aed',index:'days30to45Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days45to60',index:'days45to60', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days45to60Aed',index:'days45to60Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days60andabove',index:'days60andabove', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days60andaboveAed',index:'days60andaboveAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'agentName',index:'agentName', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                        ],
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
                     $scope.applyCurrencyColumns(subgrid_table_id, $scope.usdColsFmt2Dtl, $scope.aedColsFmt2Dtl);
                 }

                }).error(function(dtlDataList) {
                });
             }
        }).jqGrid('setGridParam', { data : hdrData }).trigger("reloadGrid");


    }


    $scope.populateARReceivableAgewiseGridFormat3 = function(hdrData){
        debugger;
        var data=[];
        $("#arAgewiseReportFormat3Grid").jqGrid({
            data: hdrData,
            datatype: "local",
            multiboxonly: true,
            autowidth: true,
            height: '100%',
            rowNum: 150,
            rowList: [50, 100, 150, 300, 500, "1000000:All"],
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Payer Code', 'Payer Name','Acct Manager','Credit days','Credit Limit',
                'Balance Amount','Balance Amount AED',
                '0 - 30 Days','0 - 30 Days AED',
                '30 - 45 Days','30 - 45 Days AED',
                '45 - 60 Days','45 - 60 Days AED',
                'Above 60 days','Above 60 days AED',
                'Location','Remarks' ],
            colModel:[
                {name:'customerCode',index:'customerCode', width:80, align:"left",searchoptions:{sopt:['cn']}},
                {name:'customerName',index:'customerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                {name:'accountManager',index:'accountManager', width:60, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                {name:'creditDays',index:'creditDays', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                {name:'creditLimit',index:'creditLimit', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'balanceAmount',index:'balanceAmount', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'balanceAmountAed',index:'balanceAmountAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days0to30',index:'days0to30', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days0to30Aed',index:'days0to30Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days30to45',index:'days30to45', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days30to45Aed',index:'days30to45Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days45to60',index:'days45to60', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'days45to60Aed',index:'days45to60Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above60',index:'above60', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'above60Aed',index:'above60Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'location',index:'location', width:80, align:"left",searchoptions:{sopt:['cn']}},
                {name:'remarks',index:'remarks', width:80, align:"left",searchoptions:{sopt:['cn']}},
                ],
            pager: "#arAgewiseReportFormat3GridPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
           footerrow: true,
           loadComplete: function () {
               var balanceAmount=0,days0to30 = 0,days30to45=0,days45to60=0,above60=0;
               var balanceAmountAed=0,days0to30Aed=0,days30to45Aed=0,days45to60Aed=0,above60Aed=0;
              var rows= jQuery("#arAgewiseReportFormat3Grid").jqGrid('getRowData');
              for(var i=0;i<rows.length;i++){
                 var row=rows[i];
                 balanceAmount += Number(row['balanceAmount']);
                 days0to30 += Number(row['days0to30']);
                 days30to45 += Number(row['days30to45']);
                 days45to60 += Number(row['days45to60']);
                 above60 += Number(row['above60']);
                 balanceAmountAed += Number(row['balanceAmountAed']);
                 days0to30Aed += Number(row['days0to30Aed']);
                 days30to45Aed += Number(row['days30to45Aed']);
                 days45to60Aed += Number(row['days45to60Aed']);
                 above60Aed += Number(row['above60Aed']);
             }
              $(this).jqGrid('footerData','set',{ customerName:'Total',
                  balanceAmount:balanceAmount.toFixed(2), days0to30:days0to30.toFixed(2),
                  days30to45:days30to45.toFixed(2), days45to60:days45to60.toFixed(2), above60:above60.toFixed(2),
                  balanceAmountAed:balanceAmountAed.toFixed(2), days0to30Aed:days0to30Aed.toFixed(2),
                  days30to45Aed:days30to45Aed.toFixed(2), days45to60Aed:days45to60Aed.toFixed(2), above60Aed:above60Aed.toFixed(2) });
          },

          gridComplete: function() {
                 var $grid = $('#arAgewiseReportFormat3Grid');
                 var balance = $grid.jqGrid('getCol', 'balanceAmount', false, 'sum');
                 var days0to30 = $grid.jqGrid('getCol', 'days0to30', false, 'sum');
                 var days30to45 = $grid.jqGrid('getCol', 'days30to45', false, 'sum');
                 var days45to60 = $grid.jqGrid('getCol', 'days45to60', false, 'sum');
                 var above60 = $grid.jqGrid('getCol', 'above60', false, 'sum');
                 var balanceAed = $grid.jqGrid('getCol', 'balanceAmountAed', false, 'sum');
                 var days0to30Aed = $grid.jqGrid('getCol', 'days0to30Aed', false, 'sum');
                 var days30to45Aed = $grid.jqGrid('getCol', 'days30to45Aed', false, 'sum');
                 var days45to60Aed = $grid.jqGrid('getCol', 'days45to60Aed', false, 'sum');
                 var above60Aed = $grid.jqGrid('getCol', 'above60Aed', false, 'sum');
                 $(this).jqGrid('footerData','set',{ groupHeadName:'Total',balanceAmount:balance,days0to30:days0to30,
                     days30to45:days30to45,days45to60:days45to60,above60:above60,
                     balanceAmountAed:balanceAed,days0to30Aed:days0to30Aed,days30to45Aed:days30to45Aed,
                     days45to60Aed:days45to60Aed,above60Aed:above60Aed});
             },
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#arAgewiseReportFormat3Grid').jqGrid ('getRowData', row_id);
                $scope.arAgewise.customerCode =rowData.customerCode;
                    
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/arAgewise/getArAgewiseDtl',$scope.arAgewise).success(function(data) {
                 if(data.success){
                     debugger;
                     var dtlDataList =data.lReceivableAgewiseDtlList;
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: dtlDataList,
                     colNames : [ 'Invoice No', 'Invoice Date',
                               'Balance Amount','Balance Amount AED',
                               '0 - 30 Days','0 - 30 Days AED',
                               '30 - 45 Days','30 - 45 Days AED',
                               '45 - 60 Days','45 - 60 Days AED',
                               'Above 60 days','Above 60 days AED' ,'Agent'],
                     colModel:[
                               {name:'invoiceNo',index:'invoiceNo', width:80, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},
                               {name:'invoiceDate',index:'invoiceDate', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                               {name:'balanceAmount',index:'balanceAmount', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'balanceAmountAed',index:'balanceAmountAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days0to30',index:'days0to30', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days0to30Aed',index:'days0to30Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days30to45',index:'days30to45', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days30to45Aed',index:'days30to45Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days45to60',index:'days45to60', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days45to60Aed',index:'days45to60Aed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days60andabove',index:'days60andabove', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'days60andaboveAed',index:'days60andaboveAed', width:60,align:"right", searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                               {name:'agentName',index:'agentName', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                        ],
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
                     $scope.applyCurrencyColumns(subgrid_table_id, $scope.usdColsFmt2Dtl, $scope.aedColsFmt2Dtl);
                 }

                }).error(function(dtlDataList) {
                });
             }
        }).jqGrid('setGridParam', { data : hdrData }).trigger("reloadGrid");


    }
});
app.controller('receivableAgewiseEntryCtrl', function($templateCache,shareArAgeWiseObject,$state, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter) {
   // $scope.isallow =  true;
    var userId;
    
    // $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    
    $scope.itemsByPage = 150;
    $scope.fulllist = [];
    $scope.pageCounters = [ 10, 25, 50, 100, 500, 1000 ];
    $scope.itemsByPage = 150;
    $scope.rowCollection = [];
    $scope.displayedCollection1 = [];
    console.log(shareArAgeWiseObject.getObj());
    $scope.arAgewise=shareArAgeWiseObject.getObj();
    console.log("$scope.arAgewise")
     console.log($scope.arAgewise)
    var companyCode;
    var fromDate;
    console.log($scope.arAgewise.companyCode)
    companyCode = $scope.arAgewise.companyCode;
    fromDate = $scope.arAgewise.fromDate;
    
/*    $scope.validateMonthwise = function(userId){
  
        var proDay = moment().format('DD')
      //  var proDay = 16
         debugger;
        if( Number(proDay) > 15 && userId == 'E322')
           {
           $scope.isallow = true;
           }
       else if ( Number(proDay) > 15 && userId != 'E322')
           
           {
           $scope.isallow = false;
           }
       
       

        
    }*/
    $scope.viewARReceivableAgewise=function(){
        $scope.isPrimary=true;
        $scope.isSecondary =false;
        $scope.isFormat3 =false;
        console.log("companyCode")
        if($scope.arAgewise.fromDate != '' ){
            $http.post('app/arAgewise/getArAgewiseHdrForEntryProject', $scope.arAgewise).success(function(data) {
                if(data.success){
                    console.log("data.lReceivableAgewiseHdrList");
                    console.log(data.lReceivableAgewiseHdrList);
                    $scope.rowCollection =data.lReceivableAgewiseHdrList;
                    $scope.fulllist =data.lReceivableAgewiseHdrList;
                    console.log("data")
                     userId = data.userId;
                    console.log(data.userId)
                }else{
                    logger.logError("No data found");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
                logger.logError("Please select valid date");
        }
        
      //  $scope.validateMonthwise(userId);

        
    }
    $scope.viewARReceivableAgewise();
    $scope.keylist = []
    $scope.saveReceivableForeCasting=function(){
   
  /*     angular.forEach( $scope.fulllist , function(value, key) {
          
           var company = value.company;
           var amt = value.foreCastingAmt;
           var payercode = value.customerCode;   
           var  Combo = company + '~'+amt+ '~'+  payercode;      
            console.log(Combo);
            $scope.keylist.push(Combo);
       });*/
       /*console.log("Combo ++ key");
       console.log( $scope.keylist);*/
        var obj={
               'lReceivableAgewiseHdrList': $scope.fulllist,
                                  'fromDate' :fromDate
              /* 'keylist'  :$scope.keylist*/
        };
        console.log("list")
        console.log(obj)
     $http.post('app/arAgewise/saveReceivableForeCasting', obj).success(function(result) {
            console.log(obj)
            debugger;
            if (result.success) {
                $scope.viewARReceivableAgewise();
                logger.logSuccess("Save successfully");
                //$state.go("app.reports.finance.receivableAgewise");
            } else {
                logger.logError("Unable to save. Please try again");
            }}).error(function(data) {
                console.log(data)
                logger.logError("Error Please Try Again");
            });
    }
    $scope.cancel = function(){
        $state.go("app.reports.finance.receivableAgewise");
    };
    
    $scope.fileUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileModal',
            scope : $scope
        });
    };

    $rootScope.uploadFile = function(element) {

        console.log("excel file");
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };
    

    $rootScope.upload = function() {
        
        console.log("upload file");
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                frmData.append("companyCode", companyCode);
                frmData.append("fromDate", fromDate);
                
                                $.ajax({
                    type : "POST",
                    url : "app/arAgewise/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if (result.success) {
                            $scope.viewARReceivableAgewise();
                            logger.logSuccess("File Uploaded Successfully");
                        } else {
                            logger.logError(result.message);
                        }

                    }

                });
            }

        }
      }else{
          logger.logError('Please choose a file !')
      }
    }
         
    
    $scope.exportfile =   function() {     
 
        console.log("displayedCollection")
        console.log($scope.rowCollection)
                        var objWholeData = {
                'lReceivableAgewiseHdrList': $scope.rowCollection
                               };  

                             $http.post("app/arAgewise/generateExcel",objWholeData).success(function(response) {
                            $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/ReceivableAgewise.xls" download="ReceivableAgewise.xls"></a>');
                                     $("#tbExcelExport").bind('click', function() {
                                     });
                                     $('#tbExcelExport').simulateClick('click');
                     
                              }).error(function(result) {
                                  logger.logError("Error Please Try Again");
                              });
                                            $.fn.simulateClick = function() {   return this.each(function() {
                                          if ('createEvent' in document) {
                                              var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                                              evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                                               this.dispatchEvent(evt);
                                           } else {
                                              this.click(); // IE
                                          }
                                      });
                                  }

                             
       
    };
    
})

