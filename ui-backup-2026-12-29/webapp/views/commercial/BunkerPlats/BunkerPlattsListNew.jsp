<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.custom-color-1 .panel-default-form .panel-heading {
    background-color: #d96825 !important;
    color: #263548;
}
a:hover,
a:focus{
    text-decoration: none;
    outline: none;
}
.vertical-tab{
    width: 100%;
    min-width: 55%;
    font-family: 'Montserrat', sans-serif;
    display: table;
}
.vertical-tab .nav-tabs{
    border: none;
    vertical-align: top;
    display: table-cell;
}
.vertical-tab .nav-tabs li{ float: none; }
.vertical-tab .nav-tabs li a{
    color: #222;
    background: transparent;
    font-size: 19px;
    font-weight: 800;
    letter-spacing: 1px;
    text-align: center;
    text-transform: uppercase;
    padding: 12px 15px 11px;
    margin: 0 0 2px 0;
    border: none;
    border-radius: 0;
    position: relative;
    z-index: 1;
    transition: all 0.3s ease 0s;
}
.vertical-tab .nav-tabs li a:hover,
.vertical-tab .nav-tabs li.active a{
    color: #222;
    background: transparent;
    border: none;
}
.vertical-tab .nav-tabs li.active a:hover,
.vertical-tab .nav-tabs li.active a{ color: #fff; }
.vertical-tab .nav-tabs li a:before{
    content: "";
    background: #444;
    height: 100%;
    width: 100%;
    transform: perspective(400px) rotateY(-85deg);
    transform-origin: right center;
    position: absolute;
    top: 0;
    left: 0;
    z-index: -1;
    transition: all 0.5s ease 0s;
}
.vertical-tab .nav-tabs li.active a:before,
.vertical-tab .nav-tabs li a:hover:before{
    background: linear-gradient(#f3ec37c7, #e96520);
    border-radius: 20px 0 0 20px;
    transform: perspective(500px) rotateX(0);
}
.vertical-tab .tab-content{
    color: #fff;
    background: #333;
    font-size: 14px;
    font-weight: 600;
    letter-spacing: 1px;
    line-height: 23px;
    padding: 20px;
    border-radius: 0 20px 20px 0;
    box-shadow: 0 0 20px -5px rgba(0,0,0,0.3);
    display: table-cell;
    
    overflow-x: auto; /* Allows horizontal scrolling */
    white-space: nowrap; /* Prevents wrapping to enable horizontal scrolling */
    max-height: 100%; /* Adjust as needed */
    
}
.vertical-tab .tab-content h3{
    color: #ffbc00;
    font-size: 20px;
    font-weight: 700;
    text-transform: uppercase;
    margin: 0 0 7px;
}

.custom-color-1 .table-striped>tbody>tr:nth-child(even) {
    background-color: #dce0bf;
}

.collapsible {
  background-color: #6a6a6a;
  color: white;
  cursor: pointer;
  padding: 8px;
  width: 100%;
  border: none;
  text-align: center;
  outline: none;
  font-size: 20px;
  font-weight: bolder;
}

.activate, .collapsible:hover {
  background-color: #414141;
}

.contentcollapsible {
  padding: 0 18px;
  max-height: 0;
  overflow: hidden;
  transition: max-height 0.2s ease-out;
  background-color: #f1f1f1;
}

#checkboxContainer {
    display: flex;
    flex-wrap: wrap;
}
.checkbox-item {
    display: flex;
    width: 45%; 
    align-items: center; 
}
.checkbox-input {
    display: flex;
    justify-content: flex-end;
    align-items: center;
}
.checkbox-item label {
    margin-bottom: 5px;
    font-size: 14px;
    font-weight: normal;
    color:black;
    font-family:sans-serif;
}
.checkbox-item .checkbox {
    margin-left: 10px; /* Space between checkbox and label */
}
.checkbox-item.col-md-6 {
    display: flex;
    justify-content: center;
    flex-direction: column;
    align-items: center;
}
.checkbox-item .checkbox-input {
    display: flex;
    justify-content: center; /* Align the checkbox at the center */
    align-items: center;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
			<%@include file="/views/layout/panel-header-form.jsp"%>

				<div class="widget-body ">
					<input type="hidden" value="${form_code}" id="form_code_id">

	<div class="panel panel-default panel-default-list">
				<div style="max-width : 98%; margin:auto; padding-top: 25px;border: 2px solid #f3c527;margin-top: 10px;padding-bottom: 10px;">
					<div class="row book-widget-row form-horizontal">
						<div class="col-sm-12 col-md-12 col-lg-12">
					<div class="col-sm-2 col-md-2 col-lg-2"></div>
							<div class="col-sm-3 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
										<label class="control-label col-md-4"> From Date </label>
										<div class="col-md-8">
											<div class="input-group input-append date" id="fromDateSearch">
												<ng-bs3-datepicker data-ng-model="bunkerPlatts.fromDateFilter" date-format="DD/MM/YYYY " 
													name="fromDateFilter"  id="fromDateSearch"  friendly-name="From Date" />	        					 
											</div>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-3 col-md-3 col-lg-3">
								<fieldset>
									<div class="form-group">
										<label class="control-label col-md-4"> To Date </label>
										<div class="col-md-8">
											<div class="input-group input-append date" id="toDateSearch">
												<ng-bs3-datepicker data-ng-model="bunkerPlatts.toDateFilter" date-format="DD/MM/YYYY " 
												name="toDateFilter"  id="toDateSearch"  friendly-name="To Date" />
        									 </div>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-3 col-md-3 col-lg-3">
								<fieldset>
									<security:authorize access="hasRole('${form_code}_${view}')">
										<button class="btn btn-info" type="button" tooltip="Search"
											ng-click="getList()" title="Search">
											<i class="fa fa-search"></i>
										</button>
									</security:authorize>
									<button class="btn btn-primary" type="button"
										ng-click="resetData()" tooltip="Reset" title="Reset">
										<i class="fa fa-undo"></i>
									</button>
									<button class="btn btn-primary" type="button"
										ng-click="exportExcel()" tooltip="Excel Export"
										title="Excel Export">
										<i class="fa fa-download"></i>
									</button> 
									<a id="excelExportBunkerPlatts" style="display:none" ng-href={{bunkerPlatts.filePath}} download={{bunkerPlatts.fileName}}></a>


									<button class="btn btn-success" ng-click="addNew()"
										tooltip="Add Platts" title="Add Platts" ng-hide="hideAddIcon">
										<span class="fa fa-plus"></span>
									</button>
									<button class="btn btn-primary" ng-click="addCalSpclPorts()"
										tooltip="Add Values for AEJEA/INCOK"
										title="Add Values for AEJEA/INCOK" ng-hide="hideAddIcon">
										<span class="fa fa-plus"></span>
									</button>
									<button
										ng-if="userId=='M001' || userId=='E981'  || userId=='E980'  || userId=='E1280'  || userId=='E1161'|| userId=='E1007' || userId=='E006'"
										class="btn btn-primary custom-tooltip ng-scope" type="button"
										ng-click="bunkerDiffTrigger()"
										style="background-color: red; border-color: red;"
										fdprocessedid="kiwprt"
										tooltip="Resending Bunker Difference Alert...!"
										title="Resending Bunker Difference Alert...!">
										<span class="fa fa-flash"></span>
									</button>
									 <button class="btn btn-info" type="button" ng-click="openFileUploadModal()" tooltip="File Upload" tooltip="Upload Platts File"
										title="Upload Platts File"><span class="fa fa-upload"></span>
									</button>
								</fieldset>
							</div>
					<div class="col-sm-1 col-md-1 col-lg-1"></div>
						</div>
					</div>
				</div>
				</div>

			<div class="panel panel-default panel-default-list">
				<br>
				<div class="panel-body"
					style="max-width: 98%; margin: auto; overflow: auto; border: 2px solid #f3c527;">
					<button class="collapsible">Header</button>
					<div class="col-sm-12 col-md-12 col-lg-12 btn btn-default contentcollapsible">
						<div class="col-md-6 col-sm-6 col-lg-6">
						<label class="control-label" style="font-weight: bold;font-size: large;color:black;">PORTS</label>
						<div id="checkboxContainer" style="margin-bottom: 10px; display: flex; flex-wrap: wrap;">
						<div class="checkbox-item">
								<label class="control-label col-md-8" style="padding-top: 10px;">SELECT ALL :</label>
								<div class="col-md-4">
                    <label class="i-checks m-b-none checkbox"> <input data-ng-click="selectAllPort(portAllStatus)"
                    	type="checkbox" class="individual-checkbox" ng-model="portAllStatus"><i style="margin-left: -22px;"></i></label>
                </div>
                </div>
               <div ng-if="tabMEStatus" ng-repeat="port in portListME" class="checkbox-item">
								<label class="control-label col-md-8" style="padding-top: 10px;">{{port.portName}}</label>
								<div class="col-md-4">
                    <label class="i-checks m-b-none checkbox">
                        <input type="checkbox" class="individual-checkbox" data-ng-click="specPort(port.portStatus)"
                        ng-model="port.portStatus"><i style="margin-left: -22px;"></i></label>
                </div>
               </div>      
               <div ng-if="tabAPStatus" ng-repeat="port in portListAP" class="checkbox-item">
								<label class="control-label col-md-8" style="padding-top: 10px;">{{port.portName}}</label>
								<div class="col-md-4">
                    <label class="i-checks m-b-none checkbox">
                        <input type="checkbox" class="individual-checkbox"  data-ng-click="specPort(port.portStatus)"
                        ng-model="port.portStatus"><i style="margin-left: -22px;"></i></label>
                </div>
               </div>      
               <div ng-if="tabEuropeStatus" ng-repeat="port in portListEurope" class="checkbox-item">
								<label class="control-label col-md-8" style="padding-top: 10px;">{{port.portName}}</label>
								<div class="col-md-4">
                    <label class="i-checks m-b-none checkbox">
                        <input type="checkbox" class="individual-checkbox"  data-ng-click="specPort(port.portStatus)"
                        ng-model="port.portStatus"><i style="margin-left: -22px;"></i></label>
                </div>
               </div>      
               <div ng-if="tabAmericaStatus" ng-repeat="port in portListAmerica" class="checkbox-item">
								<label class="control-label col-md-8" style="padding-top: 10px;">{{port.portName}}</label>
								<div class="col-md-4">
                    <label class="i-checks m-b-none checkbox">
                        <input type="checkbox" class="individual-checkbox"  data-ng-click="specPort(port.portStatus)"
                        ng-model="port.portStatus"><i style="margin-left: -22px;"></i></label>
                </div>
               </div>                
            </div>
						</div>
						<div class="col-md-6 col-sm-6 col-lg-6">
							<label class="control-label"
								style="font-weight: bold; font-size: large;color:black;">BUNKER TYPE</label>
							<div id="checkboxContainer" style="margin-bottom: 10px; display: flex; flex-wrap: wrap;">
           					 <div class="checkbox-item">
								<label class="control-label col-md-8" style="padding-top: 10px;">SELECT ALL :</label>
								<div class="col-md-4">
									<label class="i-checks m-b-none checkbox"> <input data-ng-click="selectAllBunkerType(bunkerFuelTypeAllStatus)" 
										type="checkbox" class="individual-checkbox" ng-model="bunkerFuelTypeAllStatus"><i
										style="margin-left: -22px;"></i></label>
								</div>
								</div>
								
           					 <div class="checkbox-item">
								<label class="control-label col-md-8" style="padding-top: 10px;">HSFO :</label>
								<div class="col-md-4">
									<label class="i-checks m-b-none checkbox"> <input data-ng-click="specBunkType(bunkerHSFOStatus)"
										type="checkbox" class="individual-checkbox" ng-model="bunkerHSFOStatus"><i
										style="margin-left: -22px;"></i></label>
								</div>
								</div>
								
           					 <div class="checkbox-item">
								<label class="control-label col-md-8" style="padding-top: 10px;">MGO :</label>
								<div class="col-md-4">
									<label class="i-checks m-b-none checkbox"> <input data-ng-click="specBunkType(bunkerMGOStatus)"
										type="checkbox" class="individual-checkbox" ng-model="bunkerMGOStatus"><i
										style="margin-left: -22px;"></i></label>
								</div>
								</div>
								
           					 <div class="checkbox-item" ng-show="tabAPStatus">
								<label class="control-label col-md-8" style="padding-top: 10px;">MOPS 0.5 :</label>
								<div class="col-md-4">
									<label class="i-checks m-b-none checkbox"> <input data-ng-click="specBunkType(bunkerMOPSStatus)"
										type="checkbox" class="individual-checkbox" ng-model="bunkerMOPSStatus"><i
										style="margin-left: -22px;"></i></label>
								</div>
								</div>
								
           					 <div class="checkbox-item" ng-show="tabAPStatus">
								<label class="control-label col-md-8" style="padding-top: 10px;">BIO FUEL :</label>
								<div class="col-md-4">
									<label class="i-checks m-b-none checkbox"> <input data-ng-click="specBunkType(bunkerBIOFStatus)"
										type="checkbox" class="individual-checkbox" ng-model="bunkerBIOFStatus"><i
										style="margin-left: -22px;"></i></label>
								</div>
								</div>
								
           					 <div class="checkbox-item">
								<label class="control-label col-md-8" style="padding-top: 10px;">VLSFO :</label>
								<div class="col-md-4">
									<label class="i-checks m-b-none checkbox"> <input data-ng-click="specBunkType(bunkerVLSFOStatus)"
										type="checkbox" class="individual-checkbox" ng-model="bunkerVLSFOStatus"><i
										style="margin-left: -22px;"></i></label>
								</div>
								</div>
								
           					 <div class="checkbox-item">
								<label class="control-label col-md-8" style="padding-top: 10px;">LSMGO :</label>
								<div class="col-md-4">
									<label class="i-checks m-b-none checkbox"> <input data-ng-click="specBunkType(bunkerLSMGOStatus)"
										type="checkbox" class="individual-checkbox" ng-model="bunkerLSMGOStatus"><i
										style="margin-left: -22px;"></i></label>
								</div>
								</div>
								
           					 <div class="checkbox-item" ng-show="tabEuropeStatus">
								<label class="control-label col-md-8" style="padding-top: 10px;">BIO
									FUEL UCOME :</label>
								<div class="col-md-4">
									<label class="i-checks m-b-none checkbox"> <input data-ng-click="specBunkType(bunkerBIOFUCOMEStatus)"
										type="checkbox" class="individual-checkbox" ng-model="bunkerBIOFUCOMEStatus"><i
										style="margin-left: -22px;"></i></label>
								</div>
								</div>
								
           					 <div class="checkbox-item" ng-show="tabEuropeStatus">
								<label class="control-label col-md-8" style="padding-top: 10px;">BIO
									FUEL FAME :</label>
								<div class="col-md-4">
									<label class="i-checks m-b-none checkbox"> <input data-ng-click="specBunkType(bunkerBIOFFAMEStatus)"
										type="checkbox" class="individual-checkbox" ng-model="bunkerBIOFFAMEStatus"><i
										style="margin-left: -22px;"></i></label>
								</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="panel panel-default panel-default-list">
		<br>
		<div class="panel-body-move" style="max-width : 98%; margin:auto; overflow:auto; border : 2px solid #f3c527;">
<div class="row book-widget-row">
					<div style="display: flex; justify-content: space-between; align-items: center; margin-left:82%">
												<input type="text" 
													class="form-control input-sm p-tb-14 bg-white rounded padder"
													placeholder="Search" style="width: 250px;">
											</div>
		<div style="margin-top: 20px;">		
        <div class="col-md-12">
            <div class="vertical-tab" role="tabpanel">
                <!-- Nav tabs -->
                <ul class="nav nav-tabs" role="tablist">
                    <li role="presentation" class="tablinks active"><a onclick="openCity(event, 'MIDDLE_EAST')" data-ng-click="setPortStatus('MIDDLE_EAST')" aria-controls="MIDDLE_EAST" role="tab" data-toggle="tab" id="defaultOpen">MIDDLE EAST</a></li>
                    <li role="presentation" class="tablinks"><a onclick="openCity(event, 'ASIA_PACIFIC')" data-ng-click="setPortStatus('ASIA_PACIFIC')" aria-controls="ASIA_PACIFIC" role="tab" data-toggle="tab">ASIA PACIFIC</a></li>
                    <li role="presentation" class="tablinks"><a onclick="openCity(event, 'EUROPE')" data-ng-click="setPortStatus('EUROPE')" aria-controls="EUROPE" role="tab" data-toggle="tab">EUROPE</a></li>
                    <li role="presentation" class="tablinks"><a onclick="openCity(event, 'AMERICA')" data-ng-click="setPortStatus('AMERICA')" aria-controls="AMERICA" role="tab" data-toggle="tab">AMERICA</a></li>
                </ul>
                
                <!-- Tab panes -->
                <div class="tab-content tabs">
					<div role="tabpanel" class="tabcontent tab-pane fade in active" id="MIDDLE_EAST">
												<h3>MIDDLE EAST</h3>
											<div style="overflow:scroll;">
					<div class="table-responsive" st-table="displayedCollectionME" st-safe-src="rowCollectionME">
                        <table class="table table-striped table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr height="10px">
									<th rowspan="3" class="sorting" st-sort="date" style="background-color : #ffbc00 !important; vertical-align: middle;">Date</th>
									<th rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListME[0].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForME(0)}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">FUJAIRAH</th>
									<th ng-if="portListME[0].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListME[1].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForME(1)}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;" width="97">KHOR FAKKAN</th>
									<th ng-if="portListME[1].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListME[2].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForME(2)}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">MUMBAI</th>
									<th ng-if="portListME[2].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListME[3].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForME(3)}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">COLOMBO</th>
									<th ng-if="portListME[3].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListME[4].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForME(4)}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">KUWAIT</th>
									<th ng-if="portListME[4].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<!-- <th colspan="2" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">OFFSHORE NIGERIA</th>
									<th rowspan="3" id="specialCase" style="background-color: #333 !important;"></th> -->
									<th rowspan="3" style="background-color : #ffbc00 !important; text-align: center; vertical-align: middle; font-size:17px;">Action</th>
								</tr>
								<tr>
									<th ng-if="portListME[0].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAXP00</th>
									<th ng-if="portListME[0].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARKH00</th>
									<th ng-if="portListME[0].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFFJD00</th>
									<th ng-if="portListME[0].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAXYP00</th>
									
									<th ng-if="portListME[1].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARKI00</th>
									<th ng-if="portListME[1].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFDKF00</th>
									<th ng-if="portListME[1].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MGDKF00</th>
									
									<th ng-if="portListME[2].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AASSI00</th>
									<th ng-if="portListME[2].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFDMM00</th>
									<th ng-if="portListME[2].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MGDMM00</th>
									
									<th ng-if="portListME[3].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARKK00</th>
									<th ng-if="portListME[3].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFDCL00</th>
									<th ng-if="portListME[3].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MGDCL00</th>
									
									<th ng-if="portListME[4].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAXCV00</th>
									<th ng-if="portListME[4].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFDKW00</th>
									<th ng-if="portListME[4].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MGDKW00</th>
									<!-- <th style="background-color : #ffbc00 !important; font-size:10px;">PUAGU00</th>
									<th style="background-color : #ffbc00 !important; font-size:10px;">AARKL00</th> -->
								</tr>
								<tr style="white-space: nowrap;">
									<th ng-if="portListME[0].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListME[0].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th>
									<th ng-if="portListME[0].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListME[0].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListME[1].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th>
									<th ng-if="portListME[1].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListME[1].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListME[2].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th>
									<th ng-if="portListME[2].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListME[2].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListME[3].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th>
									<th ng-if="portListME[3].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListME[3].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListME[4].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th>
									<th ng-if="portListME[4].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListME[4].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<!-- <th style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th style="background-color : #ffbc00 !important; font-size:12px;">MGO</th> -->
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="objPortMasterItemME in displayedCollectionME">
									<td title="dateNo">{{objPortMasterItemME.date}}</td>
									<td id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListME[0].portStatus && bunkerHSFOStatus" title={{objPortMasterItemME.hsfoFUJDiff}}>{{objPortMasterItemME.hsfoFUJ}}</td>
									<td ng-if="portListME[0].portStatus && bunkerMGOStatus" title={{objPortMasterItemME.mgoFUJDiff}}>{{objPortMasterItemME.mgoFUJ}}</td>
									<td ng-if="portListME[0].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemME.vlsfoFUJDiff}}>{{objPortMasterItemME.vlsfoFUJ}}</td>
									<td ng-if="portListME[0].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemME.lsmgoFUJDiff}}>{{objPortMasterItemME.lsmgoFUJ}}</td>
									<td ng-if="portListME[0].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListME[1].portStatus && bunkerMGOStatus" title={{objPortMasterItemME.mgoKHORDiff}}>{{objPortMasterItemME.mgoKHOR}}</td>
									<td ng-if="portListME[1].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemME.vlsfoKHORDiff}}>{{objPortMasterItemME.vlsfoKHOR}}</td>
									<td ng-if="portListME[1].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemME.lsmgoKHORDiff}}>{{objPortMasterItemME.lsmgoKHOR}}</td>
									<td ng-if="portListME[1].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListME[2].portStatus && bunkerMGOStatus" title={{objPortMasterItemME.mgoMUMDiff}}>{{objPortMasterItemME.mgoMUM}}</td>
									<td ng-if="portListME[2].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemME.vlsfoMUMDiff}}>{{objPortMasterItemME.vlsfoMUM}}</td>
									<td ng-if="portListME[2].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemME.lsmgoMUMDiff}}>{{objPortMasterItemME.lsmgoMUM}}</td>
									<td ng-if="portListME[2].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListME[3].portStatus && bunkerMGOStatus" title={{objPortMasterItemME.mgoCOLDiff}}>{{objPortMasterItemME.mgoCOL}}</td>
									<td ng-if="portListME[3].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemME.vlsfoCOLDiff}}>{{objPortMasterItemME.vlsfoCOL}}</td>
									<td ng-if="portListME[3].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemME.lsmgoCOLDiff}}>{{objPortMasterItemME.lsmgoCOL}}</td>
									<td ng-if="portListME[3].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListME[4].portStatus && bunkerMGOStatus" title={{objPortMasterItemME.mgoKUWADiff}}>{{objPortMasterItemME.mgoKUWA}}</td>
									<td ng-if="portListME[4].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemME.vlsfoKUWADiff}}>{{objPortMasterItemME.vlsfoKUWA}}</td>
									<td ng-if="portListME[4].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemME.lsmgoKUWADiff}}>{{objPortMasterItemME.lsmgoKUWA}}</td>
									<td ng-if="portListME[4].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<!-- <td title={{objPortMasterItemME.vlsfoNIGEDiff}}>{{objPortMasterItemME.vlsfoNIGE}}</td>
									<td title={{objPortMasterItemME.lsmgoNIGEDiff}}>{{objPortMasterItemME.lsmgoNIGE}}</td>
									<td id="specialCase" style="background-color: #333 !important;"></td> -->
									<td class="width_10 td-actions text-center"><security:authorize
											access="hasRole('${form_code}_${modify}')">
											<span> <i class="fa  fa-pencil text-success text"
												data-ng-click="EditRowME(objPortMasterItemME.bunkerCode,$index)"></i>
											</span>
										</security:authorize> <security:authorize
											access="hasRole('${form_code}_${delete}')">
											<span> <i class="fa fa-trash-o text-danger-dker text"
												data-ng-click="deleteRowME(objPortMasterItemME.bunkerCode,$index)"></i>
											</span>
										</security:authorize></td>
								</tr>
							</tbody>
						</table>
						<footer class="panel-footer panel-footer-list">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
                    </div>
                    					
                    </div>
						
                    </div>
                	<div role="tabpanel" class="tabcontent tab-pane fade" id="ASIA_PACIFIC">
                        <h3>ASIA PACIFIC</h3>
					<div class="table-responsive" st-table="displayedCollectionAP" st-safe-src="rowCollectionAP">
                        <table class="table table-striped table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr height="10px">
									<th rowspan="3" class="sorting" st-sort="date" style="background-color : #ffbc00 !important; vertical-align: middle;">Date</th>
									<th rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAP[0].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus || bunkerMOPSStatus || bunkerBIOFStatus)" colspan="{{getColspanForAP('SINGAPORE')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;" width="97">SINGAPORE</th>
									<th ng-if="portListAP[0].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus || bunkerMOPSStatus || bunkerBIOFStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAP[1].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAP('SOUTH KOREA')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">SOUTH KOREA</th>
									<th ng-if="portListAP[1].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAP[2].portStatus && bunkerVLSFOStatus" colspan="{{getColspanForAP('SOUTH KOREA (WEST)')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">SOUTH KOREA (WEST)</th>
									<th ng-if="portListAP[2].portStatus && bunkerVLSFOStatus" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAP[3].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAP('SHANGHAI')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">SHANGHAI</th>
									<th ng-if="portListAP[3].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAP[4].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAP('HONG KONG')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">HONG KONG</th>
									<th ng-if="portListAP[4].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAP[5].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus)" colspan="{{getColspanForAP('JAPAN')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">JAPAN</th>
									<th ng-if="portListAP[5].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAP[6].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus)" colspan="{{getColspanForAP('WEST JAPAN')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">WEST JAPAN</th>
									<th ng-if="portListAP[6].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAP[7].portStatus && (bunkerHSFOStatus || bunkerMGOStatus)" colspan="{{getColspanForAP('BUSAN')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">BUSAN</th>
									<th ng-if="portListAP[7].portStatus && (bunkerHSFOStatus || bunkerMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAP[8].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAP('ZHOUSHAN')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">ZHOUSHAN</th>
									<th ng-if="portListAP[8].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAP[9].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAP('MELBOURNE')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">MELBOURNE</th>
									<th ng-if="portListAP[9].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAP[10].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAP('SYDNEY')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">SYDNEY</th>
									<th ng-if="portListAP[10].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th rowspan="3" style="background-color : #ffbc00 !important; text-align: center; vertical-align: middle; font-size:17px;">Action</th>
								</tr>
								<tr>
									<th ng-if="portListAP[0].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAFT00</th>
									<th ng-if="portListAP[0].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AALMZ00</th>
									<th ng-if="portListAP[0].portStatus && bunkerMOPSStatus" style="background-color : #ffbc00 !important; font-size:10px;">AMFSA00</th>
									<th ng-if="portListAP[0].portStatus && bunkerBIOFStatus" style="background-color : #ffbc00 !important; font-size:10px;">ABUNA00</th>
									<th ng-if="portListAP[0].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFSPD00</th>
									<th ng-if="portListAP[0].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAXYO00</th>
									
									<th ng-if="portListAP[1].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAFR00</th>
									<th ng-if="portListAP[1].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAVBN00</th>
									<th ng-if="portListAP[1].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFSKD00</th>
									<th ng-if="portListAP[1].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAXYS00</th>
									
									<th ng-if="portListAP[2].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">WKMFA00</th>
									
									<th ng-if="portListAP[3].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARKD00</th>
									<th ng-if="portListAP[3].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARKE00</th>
									<th ng-if="portListAP[3].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFSHD00</th>
									<th ng-if="portListAP[3].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAXYR00</th>
									
									<th ng-if="portListAP[4].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAER00</th>
									<th ng-if="portListAP[4].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFHKD00</th>
									<th ng-if="portListAP[4].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAXYQ00</th>
									
									<th ng-if="portListAP[5].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAEV00</th>									
									<th ng-if="portListAP[5].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">POACI00</th>
									<th ng-if="portListAP[5].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFJPD00</th>
									
									<th ng-if="portListAP[6].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARJZ00</th>
									<th ng-if="portListAP[6].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARKA00</th>
									<th ng-if="portListAP[6].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">BAMFB00</th>
									
									<th ng-if="portListAP[7].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAGQ00</th>
									<th ng-if="portListAP[7].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARKJ00</th>
									
									<th ng-if="portListAP[8].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">BFDZA00</th>
									<th ng-if="portListAP[8].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFZSD00</th>
									<th ng-if="portListAP[8].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MGZSD00</th>
									
									<th ng-if="portListAP[9].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARKG00</th>
									<th ng-if="portListAP[9].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFDMB00</th>
									<th ng-if="portListAP[9].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MGDMB00</th>
									
									<th ng-if="portListAP[10].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARKF00</th>
									<th ng-if="portListAP[10].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFDSY00</th>
									<th ng-if="portListAP[10].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MGDSY00</th>
								</tr>
								<tr style="white-space: nowrap;">
									<th ng-if="portListAP[0].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAP[0].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th>
									<th ng-if="portListAP[0].portStatus && bunkerMOPSStatus" style="background-color : #ffbc00 !important; font-size:12px;">MOPS 0.5</th>
									<th ng-if="portListAP[0].portStatus && bunkerBIOFStatus" style="background-color : #ffbc00 !important; font-size:12px;">BIO FUEL</th>
									<th ng-if="portListAP[0].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAP[0].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAP[1].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAP[1].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th>
									<th ng-if="portListAP[1].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAP[1].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAP[2].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									
									<th ng-if="portListAP[3].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAP[3].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th>
									<th ng-if="portListAP[3].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAP[3].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAP[4].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAP[4].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAP[4].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAP[5].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAP[5].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th>
									<th ng-if="portListAP[5].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									
									<th ng-if="portListAP[6].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAP[6].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th>
									<th ng-if="portListAP[6].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									
									<th ng-if="portListAP[7].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAP[7].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th>
									
									<th ng-if="portListAP[8].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAP[8].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAP[8].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAP[9].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th>
									<th ng-if="portListAP[9].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAP[9].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAP[10].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th>
									<th ng-if="portListAP[10].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAP[10].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="objPortMasterItemAP in displayedCollectionAP">
									<td title="dateNo">{{objPortMasterItemAP.date}}</td>
									<td id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAP[0].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAP.hsfoSINDiff}}>{{objPortMasterItemAP.hsfoSIN}}</td>
									<td ng-if="portListAP[0].portStatus && bunkerMGOStatus" title={{objPortMasterItemAP.mgoSINDiff}}>{{objPortMasterItemAP.mgoSIN}}</td>
									<td ng-if="portListAP[0].portStatus && bunkerMOPSStatus" title={{objPortMasterItemAP.mopsSINDiff}}>{{objPortMasterItemAP.mopsSIN}}</td>
									<td ng-if="portListAP[0].portStatus && bunkerBIOFStatus" title={{objPortMasterItemAP.biofuelSINDiff}}>{{objPortMasterItemAP.biofuelSIN}}</td>
									<td ng-if="portListAP[0].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAP.vlsfoSINDiff}}>{{objPortMasterItemAP.vlsfoSIN}}</td>
									<td ng-if="portListAP[0].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAP.lsmgoSINDiff}}>{{objPortMasterItemAP.lsmgoSIN}}</td>
									<td ng-if="portListAP[0].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus || bunkerMOPSStatus || bunkerBIOFStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAP[1].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAP.hsfoSKOREADiff}}>{{objPortMasterItemAP.hsfoSKOREA}}</td>
									<td ng-if="portListAP[1].portStatus && bunkerMGOStatus" title={{objPortMasterItemAP.mgoSKOREADiff}}>{{objPortMasterItemAP.mgoSKOREA}}</td>
									<td ng-if="portListAP[1].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAP.vlsfoSKOREADiff}}>{{objPortMasterItemAP.vlsfoSKOREA}}</td>
									<td ng-if="portListAP[1].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAP.lsmgoSKOREADiff}}>{{objPortMasterItemAP.lsmgoSKOREA}}</td>
									<td ng-if="portListAP[1].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAP[2].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAP.vlsfoSKOREAWDiff}}>{{objPortMasterItemAP.vlsfoSKOREAW}}</td>
									<td ng-if="portListAP[2].portStatus && bunkerVLSFOStatus" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAP[3].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAP.hsfoSHANKAIDiff}}>{{objPortMasterItemAP.hsfoSHANKAI}}</td>
									<td ng-if="portListAP[3].portStatus && bunkerMGOStatus" title={{objPortMasterItemAP.mgoSHANKAIDiff}}>{{objPortMasterItemAP.mgoSHANKAI}}</td>
									<td ng-if="portListAP[3].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAP.vlsfoSHANKAIDiff}}>{{objPortMasterItemAP.vlsfoSHANKAI}}</td>
									<td ng-if="portListAP[3].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAP.lsmgoSHANKAIDiff}}>{{objPortMasterItemAP.lsmgoSHANKAI}}</td>
									<td ng-if="portListAP[3].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAP[4].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAP.hsfoHONKONDiff}}>{{objPortMasterItemAP.hsfoHONKON}}</td>
									<td ng-if="portListAP[4].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAP.vlsfoHONKONDiff}}>{{objPortMasterItemAP.vlsfoHONKON}}</td>
									<td ng-if="portListAP[4].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAP.lsmgoHONKONDiff}}>{{objPortMasterItemAP.lsmgoHONKON}}</td>
									<td ng-if="portListAP[4].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAP[5].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAP.hsfoJAPANDiff}}>{{objPortMasterItemAP.hsfoJAPAN}}</td>
									<td ng-if="portListAP[5].portStatus && bunkerMGOStatus" title={{objPortMasterItemAP.mgoJAPANDiff}}>{{objPortMasterItemAP.mgoJAPAN}}</td>
									<td ng-if="portListAP[5].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAP.vlsfoJAPANDiff}}>{{objPortMasterItemAP.vlsfoJAPAN}}</td>
									<td ng-if="portListAP[5].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAP[6].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAP.hsfoWJAPANDiff}}>{{objPortMasterItemAP.hsfoWJAPAN}}</td>
									<td ng-if="portListAP[6].portStatus && bunkerMGOStatus" title={{objPortMasterItemAP.mgoWJAPANDiff}}>{{objPortMasterItemAP.mgoWJAPAN}}</td>
									<td ng-if="portListAP[6].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAP.vlsfoWJAPANDiff}}>{{objPortMasterItemAP.vlsfoWJAPAN}}</td>
									<td ng-if="portListAP[6].portStatus && (bunkerHSFOStatus || bunkerMGOStatus || bunkerVLSFOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAP[7].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAP.hsfoBUSANDiff}}>{{objPortMasterItemAP.hsfoBUSAN}}</td>
									<td ng-if="portListAP[7].portStatus && bunkerMGOStatus" title={{objPortMasterItemAP.mgoBUSANDiff}}>{{objPortMasterItemAP.mgoBUSAN}}</td>
									<td ng-if="portListAP[7].portStatus && (bunkerHSFOStatus || bunkerMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAP[8].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAP.hsfoZHOUSDiff}}>{{objPortMasterItemAP.hsfoZHOUS}}</td>
									<td ng-if="portListAP[8].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAP.vlsfoZHOUSDiff}}>{{objPortMasterItemAP.vlsfoZHOUS}}</td>
									<td ng-if="portListAP[8].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAP.lsmgoZHOUSDiff}}>{{objPortMasterItemAP.lsmgoZHOUS}}</td>
									<td ng-if="portListAP[8].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAP[9].portStatus && bunkerMGOStatus" title={{objPortMasterItemAP.mgoMELBONDiff}}>{{objPortMasterItemAP.mgoMELBON}}</td>
									<td ng-if="portListAP[9].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAP.vlsfoMELBONDiff}}>{{objPortMasterItemAP.vlsfoMELBON}}</td>
									<td ng-if="portListAP[9].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAP.lsmgoMELBONDiff}}>{{objPortMasterItemAP.lsmgoMELBON}}</td>
									<td ng-if="portListAP[9].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAP[10].portStatus && bunkerMGOStatus" title={{objPortMasterItemAP.mgoSYDNYDiff}}>{{objPortMasterItemAP.mgoSYDNY}}</td>
									<td ng-if="portListAP[10].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAP.vlsfoSYDNYDiff}}>{{objPortMasterItemAP.vlsfoSYDNY}}</td>
									<td ng-if="portListAP[10].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAP.lsmgoSYDNYDiff}}>{{objPortMasterItemAP.lsmgoSYDNY}}</td>
									<td ng-if="portListAP[10].portStatus && (bunkerMGOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td class="width_10 td-actions text-center"><security:authorize
											access="hasRole('${form_code}_${modify}')">
											<span> <i class="fa  fa-pencil text-success text"
												data-ng-click="EditRowAP(objPortMasterItemAP.bunkerCode,$index)"></i>
											</span>
										</security:authorize> <security:authorize
											access="hasRole('${form_code}_${delete}')">
											<span> <i class="fa fa-trash-o text-danger-dker text"
												data-ng-click="deleteRowAP(objPortMasterItemAP.bunkerCode,$index)"></i>
											</span>
										</security:authorize></td>
								</tr>
							</tbody>
						</table>
						<footer class="panel-footer panel-footer-list">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
						
                    </div>
						
                    </div>
					<div role="tabpanel" class="tabcontent tab-pane fade" id="EUROPE">
                        <h3>EUROPE</h3>
					<div class="table-responsive" st-table="displayedCollectionEurope" st-safe-src="rowCollectionEurope">
                        <table class="table table-striped table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr height="10px">
									<th rowspan="3" class="sorting" st-sort="date" style="background-color : #ffbc00 !important; vertical-align: middle;">Date</th>
									<th rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListEurope[0].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForEurope('ALGECIRAS')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">ALGECIRAS</th>
									<th ng-if="portListEurope[0].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListEurope[1].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForEurope('GIBRALTAR')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">GIBRALTAR</th>
									<th ng-if="portListEurope[1].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListEurope[2].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForEurope('ANTWERP')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">ANTWERP</th>
									<th ng-if="portListEurope[2].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<!-- <th colspan="2" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;" width="97">CANARY ISLANDS</th>
									<th rowspan="3" id="specialCase" style="background-color: #333 !important;"></th> -->
									<th ng-if="portListEurope[3].portStatus && (bunkerHSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForEurope('DUNKIRK')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">DUNKIRK</th>
									<th ng-if="portListEurope[3].portStatus && (bunkerHSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListEurope[4].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForEurope('DURBAN')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">DURBAN</th>
									<th ng-if="portListEurope[4].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListEurope[5].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForEurope('GOTHENBURG')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">GOTHENBURG</th>
									<th ng-if="portListEurope[5].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListEurope[6].portStatus && bunkerLSMGOStatus" colspan="{{getColspanForEurope('GDANSK')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">GDANSK</th>
									<th ng-if="portListEurope[6].portStatus && bunkerLSMGOStatus" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListEurope[7].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForEurope('HAMBURG')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">HAMBURG</th>
									<th ng-if="portListEurope[7].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListEurope[8].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForEurope('ISTANBUL')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">ISTANBUL</th>
									<th ng-if="portListEurope[8].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListEurope[9].portStatus && bunkerVLSFOStatus" colspan="{{getColspanForEurope('LAS PALMAS')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">LAS PALMAS</th>
									<th ng-if="portListEurope[9].portStatus && bunkerVLSFOStatus" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<!-- <th colspan="2" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">LAS PALMAS (TENERIFE)</th>
									<th rowspan="3" id="specialCase" style="background-color: #333 !important;"></th> -->
									<th ng-if="portListEurope[10].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForEurope('LISBON')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">LISBON</th>
									<th ng-if="portListEurope[10].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListEurope[11].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForEurope('LOME')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">LOME</th>
									<th ng-if="portListEurope[11].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListEurope[12].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForEurope('MALTA')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">MALTA</th>
									<th ng-if="portListEurope[12].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<!-- <th colspan="3" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">NOVOROSSIISK</th>
									<th rowspan="3" id="specialCase" style="background-color: #333 !important;"></th> -->
									<th ng-if="portListEurope[13].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForEurope('PIRAEUS')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">PIRAEUS</th>
									<th ng-if="portListEurope[13].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListEurope[14].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus || bunkerBIOFUCOMEStatus || bunkerBIOFFAMEStatus)" colspan="{{getColspanForEurope('ROTTERDAM')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">ROTTERDAM</th>
									<th ng-if="portListEurope[14].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus || bunkerBIOFUCOMEStatus || bunkerBIOFFAMEStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListEurope[15].portStatus && (bunkerLSMGOStatus)" colspan="{{getColspanForEurope('FOBMEDCARGO')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">FOB MED CARGO</th>
									<th ng-if="portListEurope[15].portStatus && (bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<!-- <th colspan="3" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">ST. PETERSBURG</th>
									<th rowspan="3" id="specialCase" style="background-color: #333 !important;"></th> -->
									<th rowspan="3" style="background-color : #ffbc00 !important; text-align: center; vertical-align: middle; font-size:17px;">Action</th>
								</tr>
								<tr>
									<th ng-if="portListEurope[0].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAFA00</th>
									<th ng-if="portListEurope[0].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFAGD00</th>
									<th ng-if="portListEurope[0].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARSH00</th>
									
									<th ng-if="portListEurope[1].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAKAB00</th>
									<th ng-if="portListEurope[1].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFGBD00</th>
									<th ng-if="portListEurope[1].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARSU00</th>
									
									<th ng-if="portListEurope[2].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAEE00</th>
									<th ng-if="portListEurope[2].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFDAN00</th>
									<th ng-if="portListEurope[2].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARSI00</th>
									
									<!-- <th style="background-color : #ffbc00 !important; font-size:10px;">PUAGW00</th>
									<th style="background-color : #ffbc00 !important; font-size:10px;">AARKM00</th> -->
									
									<th ng-if="portListEurope[3].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAEL00</th>
									<th ng-if="portListEurope[3].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">POABT00</th>
									
									<th ng-if="portListEurope[4].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAGX00</th>
									<th ng-if="portListEurope[4].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFDBD00</th>
									<th ng-if="portListEurope[4].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAGY00</th>
									
									<th ng-if="portListEurope[5].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAVVX00</th>
									<th ng-if="portListEurope[5].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFDGT00</th>
									<th ng-if="portListEurope[5].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAVWC00</th>
									
									<th ng-if="portListEurope[6].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARSP00</th>
									
									<th ng-if="portListEurope[7].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAEQ00</th>
									<th ng-if="portListEurope[7].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFDHB00</th>
									<th ng-if="portListEurope[7].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARSZ00</th>
									
									<th ng-if="portListEurope[8].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAET00</th>
									<th ng-if="portListEurope[8].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFDIS00</th>
									<th ng-if="portListEurope[8].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">POACF00</th>
									
									<th ng-if="portListEurope[9].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFDLP00</th>
									
									<!-- <th style="background-color : #ffbc00 !important; font-size:10px;">PUAFB00</th>
									<th style="background-color : #ffbc00 !important; font-size:10px;">AARTB00</th> -->
									
									<th ng-if="portListEurope[10].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFLIS00</th>
									<th ng-if="portListEurope[10].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MGLBO00</th>
									
									<th ng-if="portListEurope[11].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAYJJ00</th>
									<th ng-if="portListEurope[11].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFLOM00</th>
									<th ng-if="portListEurope[11].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAYJL00</th>
									<!-- <th ng-if="portListEurope[11].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAYJL00</th> -->
									<!-- <th ng-if="portListEurope[11].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFLOM00</th> -->
									
									<th ng-if="portListEurope[12].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUBFH00</th>
									<th ng-if="portListEurope[12].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFMLD00</th>
									<th ng-if="portListEurope[12].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PBADH00</th>
									
									<!-- <th style="background-color : #ffbc00 !important; font-size:10px;">AASHF00</th>
									<th style="background-color : #ffbc00 !important; font-size:10px;">MFDNV00</th>
									<th style="background-color : #ffbc00 !important; font-size:10px;">AASHG00</th> -->
									
									<th ng-if="portListEurope[13].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAFL00</th>
									<th ng-if="portListEurope[13].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFPRD00</th>
									<th ng-if="portListEurope[13].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">POADG00</th>
									
									<th ng-if="portListEurope[14].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PUAFN00</th>
									<th ng-if="portListEurope[14].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFRDD00</th>
									<th ng-if="portListEurope[14].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARTG00</th>
									<th ng-if="portListEurope[14].portStatus && bunkerBIOFUCOMEStatus" style="background-color : #ffbc00 !important; font-size:10px;">ABKRA00</th>
									<th ng-if="portListEurope[14].portStatus && bunkerBIOFFAMEStatus" style="background-color : #ffbc00 !important; font-size:10px;">ABKRB00</th>
									
									<th ng-if="portListEurope[15].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAVJI00</th>
									
									<!-- <th style="background-color : #ffbc00 !important; font-size:10px;">AAHSU00</th>
									<th style="background-color : #ffbc00 !important; font-size:10px;">MFDPT00</th>
									<th style="background-color : #ffbc00 !important; font-size:10px;">AARTJ00</th> -->
								</tr>
								<tr style="white-space: nowrap;">
									<th ng-if="portListEurope[0].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListEurope[0].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListEurope[0].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListEurope[1].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListEurope[1].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListEurope[1].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListEurope[2].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListEurope[2].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListEurope[2].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<!-- <th style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th> -->
									
									<th ng-if="portListEurope[3].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListEurope[3].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListEurope[4].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListEurope[4].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListEurope[4].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListEurope[5].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListEurope[5].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListEurope[5].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListEurope[6].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListEurope[7].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListEurope[7].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListEurope[7].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListEurope[8].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListEurope[8].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListEurope[8].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListEurope[9].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									
									<!-- <th style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th> -->
									
									<th ng-if="portListEurope[10].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListEurope[10].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListEurope[11].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListEurope[11].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListEurope[11].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									<!-- <th ng-if="portListEurope[11].portStatus && bunkerMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">MGO</th> -->
									<!-- <th ng-if="portListEurope[11].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th> -->
									
									<th ng-if="portListEurope[12].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListEurope[12].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListEurope[12].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<!-- <th style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th> -->
									
									<th ng-if="portListEurope[13].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListEurope[13].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListEurope[13].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListEurope[14].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListEurope[14].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListEurope[14].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									<th ng-if="portListEurope[14].portStatus && bunkerBIOFUCOMEStatus" style="background-color : #ffbc00 !important; font-size:12px;">BIO FUEL UCOME</th>
									<th ng-if="portListEurope[14].portStatus && bunkerBIOFFAMEStatus" style="background-color : #ffbc00 !important; font-size:12px;">BIO FUEL FAME</th>
									
									<th ng-if="portListEurope[15].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<!-- <th style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th> -->
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="objPortMasterItemEurope in displayedCollectionEurope">
									<td title="dateNo">{{objPortMasterItemEurope.date}}</td>
									<td id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListEurope[0].portStatus && bunkerHSFOStatus" title={{objPortMasterItemEurope.hsfoALGDiff}}>{{objPortMasterItemEurope.hsfoALG}}</td>
									<td ng-if="portListEurope[0].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemEurope.vlsfoALGDiff}}>{{objPortMasterItemEurope.vlsfoALG}}</td>
									<td ng-if="portListEurope[0].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoALGDiff}}>{{objPortMasterItemEurope.lsmgoALG}}</td>
									<td ng-if="portListEurope[0].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListEurope[1].portStatus && bunkerHSFOStatus" title={{objPortMasterItemEurope.hsfoGIBDiff}}>{{objPortMasterItemEurope.hsfoGIB}}</td>
									<td ng-if="portListEurope[1].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemEurope.vlsfoGIBDiff}}>{{objPortMasterItemEurope.vlsfoGIB}}</td>
									<td ng-if="portListEurope[1].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoGIBDiff}}>{{objPortMasterItemEurope.lsmgoGIB}}</td>
									<td ng-if="portListEurope[1].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListEurope[2].portStatus && bunkerHSFOStatus" title={{objPortMasterItemEurope.hsfoANTWERDiff}}>{{objPortMasterItemEurope.hsfoANTWER}}</td>
									<td ng-if="portListEurope[2].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemEurope.vlsfoANTWERDiff}}>{{objPortMasterItemEurope.vlsfoANTWER}}</td>
									<td ng-if="portListEurope[2].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoANTWERDiff}}>{{objPortMasterItemEurope.lsmgoANTWER}}</td>
									<td ng-if="portListEurope[2].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<!-- <td title={{objPortMasterItemEurope.hsfoSINDiff}}>{{objPortMasterItemEurope.hsfoSIN}}</td>
									<td title={{objPortMasterItemEurope.mgoSINDiff}}>{{objPortMasterItemEurope.mgoSIN}}</td>
									<td id="specialCase" style="background-color: #333 !important;"></td> -->
									<td ng-if="portListEurope[3].portStatus && bunkerHSFOStatus" title={{objPortMasterItemEurope.hsfoDUNKIDiff}}>{{objPortMasterItemEurope.hsfoDUNKI}}</td>
									<td ng-if="portListEurope[3].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoDUNKIDiff}}>{{objPortMasterItemEurope.lsmgoDUNKI}}</td>
									<td ng-if="portListEurope[3].portStatus && (bunkerHSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListEurope[4].portStatus && bunkerHSFOStatus" title={{objPortMasterItemEurope.hsfoDURBDiff}}>{{objPortMasterItemEurope.hsfoDURB}}</td>
									<td ng-if="portListEurope[4].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemEurope.vlsfoDURBDiff}}>{{objPortMasterItemEurope.vlsfoDURB}}</td>
									<td ng-if="portListEurope[4].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoDURBDiff}}>{{objPortMasterItemEurope.lsmgoDURB}}</td>
									<td ng-if="portListEurope[4].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListEurope[5].portStatus && bunkerHSFOStatus" title={{objPortMasterItemEurope.hsfoGOTHENDiff}}>{{objPortMasterItemEurope.hsfoGOTHEN}}</td>
									<td ng-if="portListEurope[5].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemEurope.vlsfoGOTHENDiff}}>{{objPortMasterItemEurope.vlsfoGOTHEN}}</td>
									<td ng-if="portListEurope[5].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoGOTHENDiff}}>{{objPortMasterItemEurope.lsmgoGOTHEN}}</td>
									<td ng-if="portListEurope[5].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListEurope[6].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoGDANSKDiff}}>{{objPortMasterItemEurope.lsmgoGDANSK}}</td>
									<td ng-if="portListEurope[6].portStatus && bunkerLSMGOStatus" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListEurope[7].portStatus && bunkerHSFOStatus" title={{objPortMasterItemEurope.hsfoHAMBUDiff}}>{{objPortMasterItemEurope.hsfoHAMBU}}</td>
									<td ng-if="portListEurope[7].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemEurope.vlsfoHAMBUDiff}}>{{objPortMasterItemEurope.vlsfoHAMBU}}</td>
									<td ng-if="portListEurope[7].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoHAMBUDiff}}>{{objPortMasterItemEurope.lsmgoHAMBU}}</td>
									<td ng-if="portListEurope[7].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListEurope[8].portStatus && bunkerHSFOStatus" title={{objPortMasterItemEurope.hsfoISTANDiff}}>{{objPortMasterItemEurope.hsfoISTAN}}</td>
									<td ng-if="portListEurope[8].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemEurope.vlsfoISTANDiff}}>{{objPortMasterItemEurope.vlsfoISTAN}}</td>
									<td ng-if="portListEurope[8].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoISTANDiff}}>{{objPortMasterItemEurope.lsmgoISTAN}}</td>
									<td ng-if="portListEurope[8].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListEurope[9].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemEurope.vlsfoLASPALDiff}}>{{objPortMasterItemEurope.vlsfoLASPAL}}</td>
									<td ng-if="portListEurope[9].portStatus && bunkerVLSFOStatus" id="specialCase" style="background-color: #333 !important;"></td>
									<!-- <td title={{objPortMasterItemEurope.vlsfoCOLDiff}}>{{objPortMasterItemEurope.vlsfoCOL}}</td>
									<td title={{objPortMasterItemEurope.lsmgoCOLDiff}}>{{objPortMasterItemEurope.lsmgoCOL}}</td>
									<td id="specialCase" style="background-color: #333 !important;"></td> -->
									<td ng-if="portListEurope[10].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemEurope.vlsfoLISBONDiff}}>{{objPortMasterItemEurope.vlsfoLISBON}}</td>
									<td ng-if="portListEurope[10].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoLISBONDiff}}>{{objPortMasterItemEurope.lsmgoLISBON}}</td>
									<td ng-if="portListEurope[10].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListEurope[11].portStatus && bunkerHSFOStatus" title={{objPortMasterItemEurope.hsfoLOMEDiff}}>{{objPortMasterItemEurope.hsfoLOME}}</td>
									<td ng-if="portListEurope[11].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemEurope.vlsfoLOMEDiff}}>{{objPortMasterItemEurope.vlsfoLOME}}</td>
									<td ng-if="portListEurope[11].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoLOMEDiff}}>{{objPortMasterItemEurope.lsmgoLOME}}</td>
									<!-- <td ng-if="portListEurope[11].portStatus && bunkerMGOStatus" title={{objPortMasterItemEurope.mgoLOMEDiff}}>{{objPortMasterItemEurope.mgoLOME}}</td> -->
									<!-- <td ng-if="portListEurope[11].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoLOMEDiff}}>{{objPortMasterItemEurope.lsmgoLOME}}</td> -->
									<td ng-if="portListEurope[11].portStatus && (bunkerHSFOStatus || bunkerLSMGOStatus || bunkerVLSFOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListEurope[12].portStatus && bunkerHSFOStatus" title={{objPortMasterItemEurope.hsfoMALTADiff}}>{{objPortMasterItemEurope.hsfoMALTA}}</td>
									<td ng-if="portListEurope[12].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemEurope.vlsfoMALTADiff}}>{{objPortMasterItemEurope.vlsfoMALTA}}</td>
									<td ng-if="portListEurope[12].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoMALTADiff}}>{{objPortMasterItemEurope.lsmgoMALTA}}</td>
									<td ng-if="portListEurope[12].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<!-- <td title={{objPortMasterItemEurope.vlsfoCOLDiff}}>{{objPortMasterItemEurope.vlsfoCOL}}</td>
									<td title={{objPortMasterItemEurope.lsmgoCOLDiff}}>{{objPortMasterItemEurope.lsmgoCOL}}</td>
									<td title={{objPortMasterItemEurope.lsmgoCOLDiff}}>{{objPortMasterItemEurope.lsmgoCOL}}</td>
									<td id="specialCase" style="background-color: #333 !important;"></td> -->
									<td ng-if="portListEurope[13].portStatus && bunkerHSFOStatus" title={{objPortMasterItemEurope.hsfoPIRAEDiff}}>{{objPortMasterItemEurope.hsfoPIRAE}}</td>
									<td ng-if="portListEurope[13].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemEurope.vlsfoPIRAEDiff}}>{{objPortMasterItemEurope.vlsfoPIRAE}}</td>
									<td ng-if="portListEurope[13].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoPIRAEDiff}}>{{objPortMasterItemEurope.lsmgoPIRAE}}</td>
									<td ng-if="portListEurope[13].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListEurope[14].portStatus && bunkerHSFOStatus" title={{objPortMasterItemEurope.hsfoROTTDiff}}>{{objPortMasterItemEurope.hsfoROTT}}</td>
									<td ng-if="portListEurope[14].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemEurope.vlsfoROTTDiff}}>{{objPortMasterItemEurope.vlsfoROTT}}</td>
									<td ng-if="portListEurope[14].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoROTTDiff}}>{{objPortMasterItemEurope.lsmgoROTT}}</td>
									<td ng-if="portListEurope[14].portStatus && bunkerBIOFUCOMEStatus" title={{objPortMasterItemEurope.biofuelucomeROTTDiff}}>{{objPortMasterItemEurope.biofuelucomeROTT}}</td>
									<td ng-if="portListEurope[14].portStatus && bunkerBIOFFAMEStatus" title={{objPortMasterItemEurope.biofuelfameROTTDiff}}>{{objPortMasterItemEurope.biofuelfameROTT}}</td>
									<td ng-if="portListEurope[14].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus || bunkerBIOFUCOMEStatus || bunkerBIOFFAMEStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListEurope[15].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemEurope.lsmgoFOBMEDDiff}}>{{objPortMasterItemEurope.lsmgoFOBMED}}</td>
									<td ng-if="portListEurope[15].portStatus && (bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<!-- <td title={{objPortMasterItemEurope.vlsfoCOLDiff}}>{{objPortMasterItemEurope.vlsfoCOL}}</td>
									<td title={{objPortMasterItemEurope.lsmgoCOLDiff}}>{{objPortMasterItemEurope.lsmgoCOL}}</td>
									<td title={{objPortMasterItemEurope.lsmgoCOLDiff}}>{{objPortMasterItemEurope.lsmgoCOL}}</td>
									<td id="specialCase" style="background-color: #333 !important;"></td> -->
									<td class="width_10 td-actions text-center"><security:authorize
											access="hasRole('${form_code}_${modify}')">
											<span> <i class="fa  fa-pencil text-success text"
												data-ng-click="EditRowEurope(objPortMasterItemEurope.bunkerCode,$index)"></i>
											</span>
										</security:authorize> <security:authorize
											access="hasRole('${form_code}_${delete}')">
											<span> <i class="fa fa-trash-o text-danger-dker text"
												data-ng-click="deleteRowEurope(objPortMasterItemEurope.bunkerCode,$index)"></i>
											</span>
										</security:authorize></td>
								</tr>
							</tbody>
						</table>
						<footer class="panel-footer panel-footer-list">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
                    </div>
						
                    </div>
					<div role="tabpanel" class="tabcontent tab-pane fade" id="AMERICA">
                        <h3>AMERICA</h3>
					<div class="table-responsive" st-table="displayedCollectionAmerica" st-safe-src="rowCollectionAmerica">
                        <table class="table table-striped table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr height="10px">
									<th rowspan="3" class="sorting" st-sort="date" style="background-color : #ffbc00 !important; vertical-align: middle;">Date</th>
									<th rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[0].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('LOS ANGELES')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">LOS ANGELES</th>
									<th ng-if="portListAmerica[0].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[1].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('SAN FRANCISCO')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;" width="97">SAN FRANCISCO</th>
									<th ng-if="portListAmerica[1].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[2].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('NEW YORK')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">NEW YORK</th>
									<th ng-if="portListAmerica[2].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[3].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('BUENOS AIRES')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">BUENOS AIRES</th>
									<th ng-if="portListAmerica[3].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[4].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('CALLAO')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">CALLAO</th>
									<th ng-if="portListAmerica[4].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[5].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('CARTAGENA')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">CARTAGENA</th>
									<th ng-if="portListAmerica[5].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[6].portStatus && (bunkerHSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('CHARLESTON')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">CHARLESTON</th>
									<th ng-if="portListAmerica[6].portStatus && (bunkerHSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[7].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('GUAYAQUIL')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">GUAYAQUIL</th>
									<th ng-if="portListAmerica[7].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[8].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('HOUSTON')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">HOUSTON</th>
									<th ng-if="portListAmerica[8].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[9].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('LIBERTAD')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">LIBERTAD</th>
									<th ng-if="portListAmerica[9].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[10].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('MONTEVIDEO')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">MONTEVIDEO</th>
									<th ng-if="portListAmerica[10].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[11].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('MONTREAL')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">MONTREAL</th>
									<th ng-if="portListAmerica[11].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[12].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('NEW ORLEANS')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">NEW ORLEANS</th>
									<th ng-if="portListAmerica[12].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[13].portStatus && (bunkerHSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('NORFOLK')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">NORFOLK</th>
									<th ng-if="portListAmerica[13].portStatus && (bunkerHSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[14].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('PHILADELPHIA')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">PHILADELPHIA</th>
									<th ng-if="portListAmerica[14].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[15].portStatus && (bunkerHSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('SANTOS')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">SANTOS</th>
									<th ng-if="portListAmerica[15].portStatus && (bunkerHSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[16].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('SEATTLE')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">SEATTLE</th>
									<th ng-if="portListAmerica[16].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th ng-if="portListAmerica[17].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" colspan="{{getColspanForAmerica('VANCOUVER')}}" style="background-color : #ffbc00 !important; text-align: center; font-size:17px;">VANCOUVER</th>
									<th ng-if="portListAmerica[17].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" rowspan="3" id="specialCase" style="background-color: #333 !important;"></th>
									<th rowspan="3" style="background-color : #ffbc00 !important; text-align: center; vertical-align: middle; font-size:17px;">Action</th>
								</tr>
								<tr>
									<th ng-if="portListAmerica[0].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAGPM00</th>
									<th ng-if="portListAmerica[0].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFLAD00</th>
									<th ng-if="portListAmerica[0].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAWWY00</th>
									
									<th ng-if="portListAmerica[1].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAGRX00</th>
									<th ng-if="portListAmerica[1].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AMFSF00</th>
									<th ng-if="portListAmerica[1].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAWYF00</th>
									
									<th ng-if="portListAmerica[2].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAGQN00</th>
									<th ng-if="portListAmerica[2].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFNYD00</th>
									<th ng-if="portListAmerica[2].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAWYB00</th>
									
									<th ng-if="portListAmerica[3].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFBAD00</th>
									<th ng-if="portListAmerica[3].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PBABR00</th>
									
									<th ng-if="portListAmerica[4].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AMFCA00</th>									
									<th ng-if="portListAmerica[4].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PBABW00</th>
									
									<th ng-if="portListAmerica[5].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFCRD00</th>
									<th ng-if="portListAmerica[5].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PBACW00</th>
									
									<th ng-if="portListAmerica[6].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAMNV00</th>
									<th ng-if="portListAmerica[6].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAWWV00</th>
									
									<th ng-if="portListAmerica[7].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AMFGY00</th>
									<th ng-if="portListAmerica[7].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAJOG00</th>
									
									<th ng-if="portListAmerica[8].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAGPD00</th>
									<th ng-if="portListAmerica[8].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFHOD00</th>
									<th ng-if="portListAmerica[8].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAWWX00</th>
									
									<th ng-if="portListAmerica[9].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AMFLB00</th>									
									<th ng-if="portListAmerica[9].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PBABY00</th>
									
									<th ng-if="portListAmerica[10].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AMFMT00</th>
									<th ng-if="portListAmerica[10].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">PBADA00</th>
									
									<th ng-if="portListAmerica[11].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AARUP00</th>
									<th ng-if="portListAmerica[11].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AMFMO00</th>
									<th ng-if="portListAmerica[11].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAWWZ00</th>
									
									<th ng-if="portListAmerica[12].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAGQE00</th>
									<th ng-if="portListAmerica[12].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFNOD00</th>
									<th ng-if="portListAmerica[12].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAWYA00</th>
									
									<th ng-if="portListAmerica[13].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAGQW00</th>
									<th ng-if="portListAmerica[13].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAWYC00</th>
									
									<th ng-if="portListAmerica[14].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAGRF00</th>
									<th ng-if="portListAmerica[14].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFPAD00</th>
									<th ng-if="portListAmerica[14].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAWYD00</th>
									
									<th ng-if="portListAmerica[15].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFSAD00</th>
									<th ng-if="portListAmerica[15].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAXWO00</th>
									
									<th ng-if="portListAmerica[16].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAGSG00</th>
									<th ng-if="portListAmerica[16].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFSED00</th>
									<th ng-if="portListAmerica[16].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAWYL00</th>
									
									<th ng-if="portListAmerica[17].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAJKU00</th>
									<th ng-if="portListAmerica[17].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:10px;">MFVAD00</th>
									<th ng-if="portListAmerica[17].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:10px;">AAWYM00</th>
								</tr>
								<tr style="white-space: nowrap;">
									<th ng-if="portListAmerica[0].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAmerica[0].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[0].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[1].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAmerica[1].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[1].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[2].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAmerica[2].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[2].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[3].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[3].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[4].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>									
									<th ng-if="portListAmerica[4].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[5].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[5].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[6].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAmerica[6].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[7].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[7].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[8].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAmerica[8].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[8].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[9].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[9].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[10].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[10].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[11].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAmerica[11].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[11].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[12].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAmerica[12].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[12].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[13].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAmerica[13].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[14].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAmerica[14].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[14].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[15].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAmerica[15].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[16].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAmerica[16].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[16].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
									
									<th ng-if="portListAmerica[17].portStatus && bunkerHSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">HSFO</th>
									<th ng-if="portListAmerica[17].portStatus && bunkerVLSFOStatus" style="background-color : #ffbc00 !important; font-size:12px;">VLSFO</th>
									<th ng-if="portListAmerica[17].portStatus && bunkerLSMGOStatus" style="background-color : #ffbc00 !important; font-size:12px;">LSMGO</th>
								
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
									ng-repeat="objPortMasterItemAmerica in displayedCollectionAmerica">
									<td title="dateNo">{{objPortMasterItemAmerica.date}}</td>
									<td id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[0].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAmerica.hsfoLOSANGDiff}}>{{objPortMasterItemAmerica.hsfoLOSANG}}</td>
									<td ng-if="portListAmerica[0].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoLOSANGDiff}}>{{objPortMasterItemAmerica.vlsfoLOSANG}}</td>
									<td ng-if="portListAmerica[0].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoLOSANGDiff}}>{{objPortMasterItemAmerica.lsmgoLOSANG}}</td>
									<td ng-if="portListAmerica[0].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[1].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAmerica.hsfoSANFRANDiff}}>{{objPortMasterItemAmerica.hsfoSANFRAN}}</td>
									<td ng-if="portListAmerica[1].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoSANFRANDiff}}>{{objPortMasterItemAmerica.vlsfoSANFRAN}}</td>
									<td ng-if="portListAmerica[1].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoSANFRANDiff}}>{{objPortMasterItemAmerica.lsmgoSANFRAN}}</td>
									<td ng-if="portListAmerica[1].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[2].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAmerica.hsfoNEWYORDiff}}>{{objPortMasterItemAmerica.hsfoNEWYOR}}</td>
									<td ng-if="portListAmerica[2].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoNEWYORDiff}}>{{objPortMasterItemAmerica.vlsfoNEWYOR}}</td>
									<td ng-if="portListAmerica[2].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoNEWYORDiff}}>{{objPortMasterItemAmerica.lsmgoNEWYOR}}</td>
									<td ng-if="portListAmerica[2].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[3].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoBUENOSDiff}}>{{objPortMasterItemAmerica.vlsfoBUENOS}}</td>
									<td ng-if="portListAmerica[3].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoBUENOSDiff}}>{{objPortMasterItemAmerica.lsmgoBUENOS}}</td>
									<td ng-if="portListAmerica[3].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[4].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoCALLAODiff}}>{{objPortMasterItemAmerica.vlsfoCALLAO}}</td>
									<td ng-if="portListAmerica[4].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoCALLAODiff}}>{{objPortMasterItemAmerica.lsmgoCALLAO}}</td>
									<td ng-if="portListAmerica[4].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[5].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoCARTADiff}}>{{objPortMasterItemAmerica.vlsfoCARTA}}</td>
									<td ng-if="portListAmerica[5].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoCARTADiff}}>{{objPortMasterItemAmerica.lsmgoCARTA}}</td>
									<td ng-if="portListAmerica[5].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[6].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAmerica.hsfoCHARLDiff}}>{{objPortMasterItemAmerica.hsfoCHARL}}</td>
									<td ng-if="portListAmerica[6].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoCHARLDiff}}>{{objPortMasterItemAmerica.lsmgoCHARL}}</td>
									<td ng-if="portListAmerica[6].portStatus && (bunkerHSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[7].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoGUAYADiff}}>{{objPortMasterItemAmerica.vlsfoGUAYA}}</td>
									<td ng-if="portListAmerica[7].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoGUAYADiff}}>{{objPortMasterItemAmerica.lsmgoGUAYA}}</td>
									<td ng-if="portListAmerica[7].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[8].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAmerica.hsfoHOUSTONDiff}}>{{objPortMasterItemAmerica.hsfoHOUSTON}}</td>
									<td ng-if="portListAmerica[8].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoHOUSTONDiff}}>{{objPortMasterItemAmerica.vlsfoHOUSTON}}</td>
									<td ng-if="portListAmerica[8].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoHOUSTONDiff}}>{{objPortMasterItemAmerica.lsmgoHOUSTON}}</td>
									<td ng-if="portListAmerica[8].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[9].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoLIBERTDiff}}>{{objPortMasterItemAmerica.vlsfoLIBERT}}</td>
									<td ng-if="portListAmerica[9].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoLIBERTDiff}}>{{objPortMasterItemAmerica.lsmgoLIBERT}}</td>
									<td ng-if="portListAmerica[9].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[10].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoMONTEDiff}}>{{objPortMasterItemAmerica.vlsfoMONTE}}</td>
									<td ng-if="portListAmerica[10].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoMONTEDiff}}>{{objPortMasterItemAmerica.lsmgoMONTE}}</td>
									<td ng-if="portListAmerica[10].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[11].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAmerica.hsfoMONTRDiff}}>{{objPortMasterItemAmerica.hsfoMONTR}}</td>
									<td ng-if="portListAmerica[11].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoMONTRDiff}}>{{objPortMasterItemAmerica.vlsfoMONTR}}</td>
									<td ng-if="portListAmerica[11].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoMONTRDiff}}>{{objPortMasterItemAmerica.lsmgoMONTR}}</td>
									<td ng-if="portListAmerica[11].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[12].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAmerica.hsfoNEWORLDiff}}>{{objPortMasterItemAmerica.hsfoNEWORL}}</td>
									<td ng-if="portListAmerica[12].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoNEWORLDiff}}>{{objPortMasterItemAmerica.vlsfoNEWORL}}</td>
									<td ng-if="portListAmerica[12].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoNEWORLDiff}}>{{objPortMasterItemAmerica.lsmgoNEWORL}}</td>
									<td ng-if="portListAmerica[12].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[13].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAmerica.hsfoNORFOLKDiff}}>{{objPortMasterItemAmerica.hsfoNORFOLK}}</td>
									<td ng-if="portListAmerica[13].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoNORFOLKDiff}}>{{objPortMasterItemAmerica.lsmgoNORFOLK}}</td>
									<td ng-if="portListAmerica[13].portStatus && (bunkerHSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[14].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAmerica.hsfoPHILADiff}}>{{objPortMasterItemAmerica.hsfoPHILA}}</td>
									<td ng-if="portListAmerica[14].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoPHILADiff}}>{{objPortMasterItemAmerica.vlsfoPHILA}}</td>
									<td ng-if="portListAmerica[14].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoPHILADiff}}>{{objPortMasterItemAmerica.lsmgoPHILA}}</td>
									<td ng-if="portListAmerica[14].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[15].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoSANTOSDiff}}>{{objPortMasterItemAmerica.vlsfoSANTOS}}</td>
									<td ng-if="portListAmerica[15].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoSANTOSDiff}}>{{objPortMasterItemAmerica.lsmgoSANTOS}}</td>
									<td ng-if="portListAmerica[15].portStatus && (bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[16].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAmerica.hsfoSEATTLDiff}}>{{objPortMasterItemAmerica.hsfoSEATTL}}</td>
									<td ng-if="portListAmerica[16].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoSEATTLDiff}}>{{objPortMasterItemAmerica.vlsfoSEATTL}}</td>
									<td ng-if="portListAmerica[16].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoSEATTLDiff}}>{{objPortMasterItemAmerica.lsmgoSEATTL}}</td>
									<td ng-if="portListAmerica[16].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td ng-if="portListAmerica[17].portStatus && bunkerHSFOStatus" title={{objPortMasterItemAmerica.hsfoVANCOUDiff}}>{{objPortMasterItemAmerica.hsfoVANCOU}}</td>
									<td ng-if="portListAmerica[17].portStatus && bunkerVLSFOStatus" title={{objPortMasterItemAmerica.vlsfoVANCOUDiff}}>{{objPortMasterItemAmerica.vlsfoVANCOU}}</td>
									<td ng-if="portListAmerica[17].portStatus && bunkerLSMGOStatus" title={{objPortMasterItemAmerica.lsmgoVANCOUDiff}}>{{objPortMasterItemAmerica.lsmgoVANCOU}}</td>
									<td ng-if="portListAmerica[17].portStatus && (bunkerHSFOStatus || bunkerVLSFOStatus || bunkerLSMGOStatus)" id="specialCase" style="background-color: #333 !important;"></td>
									<td class="width_10 td-actions text-center"><security:authorize
											access="hasRole('${form_code}_${modify}')">
											<span> <i class="fa  fa-pencil text-success text"
												data-ng-click="EditRowAmerica(objPortMasterItemAmerica.bunkerCode,$index)"></i>
											</span>
										</security:authorize> <security:authorize
											access="hasRole('${form_code}_${delete}')">
											<span> <i class="fa fa-trash-o text-danger-dker text"
												data-ng-click="deleteRowAmerica(objPortMasterItemAmerica.bunkerCode,$index)"></i>
											</span>
										</security:authorize></td>
								</tr>
							</tbody>
						</table>
						<footer class="panel-footer panel-footer-list">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
                    </div>
						
                    </div>
                </div>
            </div>
        </div>
</div>
</div>
</div>
</div>
</div>
</div>
</div>

<script>
function openCity(evt, cityName) {
	debugger;
    console.log("Hi");
	  var i, tabcontent, tablinks;
	  tabcontent = document.getElementsByClassName("tabcontent");
	  for (i = 0; i < tabcontent.length; i++) {
	    tabcontent[i].style.display = "none";
	  }
	  tablinks = document.getElementsByClassName("tablinks");
	  for (i = 0; i < tablinks.length; i++) {
	    tablinks[i].className = tablinks[i].className.replace(" active", "");
	  }
	  document.getElementById(cityName).style.display = "block";
	  evt.currentTarget.className += " active";
	  $('#'+cityName).addClass('tabcontent tab-pane fade in active');
	  

	  var coll = document.getElementsByClassName("collapsible");
	  var i;

	  for (i = 0; i < coll.length; i++) {
	      var content = coll[i].nextElementSibling;
	      if (content.style.maxHeight){
		    	coll[i].classList.toggle("activate");
	        content.style.maxHeight = null;
	      }
	  }
	}

</script>

<script>
debugger;
const tabContent = document.querySelector('.panel-body-move');
let scrollInterval;
tabContent.addEventListener('mousemove', function(event) {
    // Calculate the distance from the mouse to the right edge
    const distanceToRight = tabContent.offsetWidth - event.clientX + tabContent.getBoundingClientRect().left;

    // If the mouse is within 50px of the right edge, start scrolling
    if (distanceToRight < 50) {
        if (!scrollInterval) {
            scrollInterval = setInterval(function() {
                tabContent.scrollLeft += 2; // Adjust scroll speed
            }, 10); // Adjust interval speed
        }
    } else {
        // If the mouse moves away from the right edge, stop scrolling
        clearInterval(scrollInterval);
        scrollInterval = null;
    }
});

tabContent.addEventListener('mouseleave', function() {
    clearInterval(scrollInterval);
    scrollInterval = null;
});
</script>

<script>
const tabContent = document.querySelector('.panel-body-move');
let scrollInterval;

tabContent.addEventListener('mousemove', function(event) {
    const boundingRect = tabContent.getBoundingClientRect();
    const distanceToRight = boundingRect.right - event.clientX; // Distance from the right edge
    const distanceToLeft = event.clientX - boundingRect.left; // Distance from the left edge

    // If mouse is within 50px of the right edge, scroll to the right
    if (distanceToRight < 50) {
        clearInterval(scrollInterval);
        scrollInterval = setInterval(function() {
            tabContent.scrollLeft += 2; // Adjust scroll speed for right scroll
        }, 10); // Adjust interval speed for right scroll
    }
    // If mouse is within 50px of the left edge, scroll to the left
    else if (distanceToLeft < 50) {
        clearInterval(scrollInterval);
        scrollInterval = setInterval(function() {
            tabContent.scrollLeft -= 2; // Adjust scroll speed for left scroll
        }, 10); // Adjust interval speed for left scroll
    } else {
        // Stop scrolling if mouse is not near the edges
        clearInterval(scrollInterval);
    }
});

tabContent.addEventListener('mouseleave', function() {
    clearInterval(scrollInterval);
});
</script>

<script>
var coll = document.getElementsByClassName("collapsible");
var i;

for (i = 0; i < coll.length; i++) {
  coll[i].addEventListener("click", function() {
    this.classList.toggle("activate");
    var content = this.nextElementSibling;
    if (content.style.maxHeight){
      content.style.maxHeight = null;
    } else {
      content.style.maxHeight = content.scrollHeight + "px";
    } 
  });
}
</script>

<script type="text/ng-template" id="custratereqbulkfileupload">
<div class="modal-header">File Upload</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">
   <!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
   <input type="file" class="form-control btn-primary" name="pdffile" onchange="angular.element(this).scope().uploadFilePDF(this)" accept=".pdf" />
  </div>
 </div> 
</div>
<div class="modal-footer">
 <button class="btn btn-info" type="button" ng-click="uploadPdfRate()">OK</button>
 <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>