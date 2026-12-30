<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.font-size-10 {
	font-size: 13px;
	width: 68px;
}


.custom-width-90 .ngdialog-content {
    width: 95% !important;
    max-width: 1600px !important;
}


#new {
	font-size: 20px !important;
	margin: 1px 0px 0px 0px;
	color: rgba(23, 38, 129, 0.83);
}

/* #help_cls { */
/* 	position: absolute; */
/* 	margin-left: 9px; */
/* 	height:100% !important; */
/* 	width:3%; */
/* 	left:23%; */
/* } */
.panel-title {
	font-weight: bold;
	font-size: 14px !important;
}

/* div.popover fade bottom in{ */
/*     left: 277.516px !important; */

/*     width: 94% !important; */
/*     } */
.popover.bottom {
	width: 100% !important;
	max-width: 400px !important;
	margin-left: -2px !important;
}

.popover-title {
	text-align: center;
	font-weight: bold;
}

.hidden {
    display: none;
}

</style>
<div class="wrapper-md">
	<form class="form-horizontal " name="reportHeaderForm">
		<div class="panel panel-default panel-default-form"
			data-st-table="displayedCollection" data-st-safe-src="rowCollection">
			<%@include file="/views/layout/panel-header-form.jsp"%>
			<marquee behavior="scroll" direction="left"
				onmouseover="this.stop();" onmouseout="this.start();">
				<span style="color: red;">*VGM, Signing Party, Weight Method,
					Ref. Number columns are newly added in the Slot message. VGM and
					Sub Slot columns are mandatory. Please download and use the latest
					Slot message Template for Upload.</span>
			</marquee>
			<div class="panel-body jarvis-content "
				data-st-table="slotMessageItems" data-st-safe-src="slotMessageList">

				<div class="widget-body ">
					<input type="hidden" value="${form_code}" id="form_code_id">

					<div class="form-horizontal">
						<%@include file="/views/layout/report-header.jsp"%>

					</div>
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">

								<button type="button" id="help_cls"
									class="btn btn-default ng-scope" data-toggle="popover" title=""
									data-container="body" data-popover="true" data-html="true"
									data-placement="bottom"
									data-content="<div class=&quot;panel-group&quot; id=&quot;accordion&quot; role=&quot;tablist&quot; aria-multiselectable=&quot;true&quot;>
  <div class=&quot;panel panel-success&quot;>
									<div class=&quot;panel-heading&quot; role=&quot;tab&quot;
										id=&quot;headingOne&quot;>
										<h4 class=&quot;panel-title&quot;>
											<a role=&quot;button&quot; data-toggle=&quot;collapse&quot;
												data-parent=&quot;#accordion&quot;
												href=&quot;.collapseOne&quot; aria-expanded=&quot;true&quot;
												aria-controls=&quot;collapseOne&quot;> How to load and
												Map Car Containers? </a>
										</h4>
									</div>
									<div class=&quot;collapseOne
										collapse&quot; class=&quot;panel-collapse collapse
										in&quot; role=&quot;tabpanel&quot;
										aria-labelledby=&quot;headingOne&quot;>
										<div class=&quot;panel-body&quot;>
											&#x2729; FLS and Slot Message should have the text <b>CARCNT
											</b> <br> (FLS &#10140; WO# column, Slot Message &#10140;
											Remarks column) <br> <br> &#x2729; Container
											Mapping should be done manually and the containers will be
											mapped by default based on the text <b>CARCNT</b> in slot
											Message and FLS.

										</div>
									</div>
							</div>
						</div>
						" data-original-title="Help" aria-describedby="popover673899"> <i
							id="new" class="fa fa-info-circle" aria-hidden="true"></i>
						</button>

						<security:authorize access="hasRole('${form_code}_${upload}')">
							<button class="btn btn-danger" type="button"
								style="background-color: blueviolet; border-color: blueviolet;"
								ng-click="fileUpload()">Upload</button>
						</security:authorize>

						<security:authorize access="hasRole('${form_code}_${upload}')">
							<button class="btn btn-danger" type="button"
								style="background-color: blueviolet; border-color: blueviolet;"
								ng-click="add()">Compare& Add</button>
						</security:authorize>
						<security:authorize access="hasRole('${form_code}_${view}')">
							<button class="btn btn-success" ng-click="view()">View</button>
						</security:authorize>
						<security:authorize access="hasRole('${form_code}_${export}')">
							<button class="btn btn-primary" ng-click="exportSMExcel()"
							ng-disabled="isSMExporting">
								Export Excel</button>
						</security:authorize>
						<security:authorize access="hasRole('${form_code}_${view}')">
							<button class="btn btn-success" ng-click="bulkView()">
								Bulk View
								<!--    <input type="submit" class="btn btn-success" value="Bulk View"> -->

							</button>
						</security:authorize>
						<security:authorize access="hasRole('${form_code}_${delete}')">
							<button class="btn btn-danger" ng-click="bulkDelete()">
								Bulk Delete</button>
						</security:authorize>
						<button class="btn btn-primary"
							ng-click="viewUpdateCustomer(reportHeader)">Update
							Customer</button>
						<button class="btn btn-info ng-scope" ng-click="reset()">
							Reset</button>
					</div>
				</div>

			</div>
		</div>
		<div class="dynamic-table m-t-sm"
			data-ng-if="messageHeaderList.length > 0">
			<header id="btntoggle" data-role="heading"
				class="btn btn-default col-sm-12 col-md-12 col-lg-12"
				data-ng-click="isCollapsed = !isCollapsed">
				<div class="row">
					<a>Report Header</a>
				</div>
			</header>
			<div data-role="content" class="form-horizontal panel"
				data-collapse="isCollapsed">
				<ul class="dragList row list-unstyled">
					<li data-ng-repeat="column in messageHeaderList"
						data-ng-drop="true"
						data-ng-drop-success="onDropComplete($index, $data,$event)"
						class="col-sm-3 col-md-3 col-lg-3">
						<div class="row" data-ng-drag="true" data-ng-drag-data="column">
							<label class="control-label col-md-8" >{{column.title}} :</label>
							<div class="col-md-4">
								<label class="i-checks m-b-none checkbox"> <input
									type="checkbox" data-ng-click="getSelectedColumn(column); view()"
									data-ng-model="column.visible"
									data-ng-disabled="column.isDefault" /><i></i>
								</label>
							</div>
						</div>
					</li>
					<li class="col-md-3 col-sm-3 col-lg-3 last-child"
						data-ng-drop="true"
						data-ng-drop-success="onDropComplete($index, $data,$event)">
						<div class="row">
							<div class="col-md-4">
								<label class="i-checks m-b-none checkbox"> </label>
							</div>
						</div>
					</li>
				</ul>
				<a id="slotExport" stype="display:none"
					href="filePath/SlotMessage.xlsx" download="SlotMessage.xlsx"></a>
				<!-- <div class="form-actions">
    <div class="row">
    <div class=" col-md-12">
    <button class="btn btn-default btn-success" data-ng-click="filterColumn()">Filter</button>
    </div>
    </div>
    </div> -->

			</div>
			<div class="panel panel-default panel-default-list"
				st-table="displayedCollection" st-safe-src="rowCollection">
				<div class="col-md-4  p-l-0 p-r-0 pull-right" ng-if="!isBulkView">
					<input type="text" st-search=""
						class="form-control input-sm p-tb-14 bg-white rounded padder"
						placeholder="Search">
				</div>
				<div class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm"
					data-ng-if="columnHeader.length > 0 && slotMessageItems.length > 0">
					<!-- <table class="table table-striped b-t b-light table-hover dataTable no-footer">
         <thead class="dataTables-Main-Head">
         <tr>
         <th  class="sorting"  data-st-sort="column.id"  data-ng-repeat ="column in columnHeader" 
          data-ng-class={hide:(!column.visible)}><span ng-if="column.columnType == null ">{{column.title}}</span>
          <label class="i-checks m-b-none" ng-if="column.columnType != null">
	         <input type="checkbox" id="slotMsgChkAll" ng-model="slotMsgChkAll" ng-change="checkSlotMsgAll(slotMsgChkAll)">
	        <i></i>
	        </label>
          </th>
         </tr>
         </thead>
    	<tr data-ng-repeat="item in slotMessageItems" data-item="item"  data-columns="columnHeader">
    	</tr>
  	</table> -->
					<div ng-if="isBulkView">
						<table
							class="table table-striped b-t b-light table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="width_1"><label class="i-checks m-b-none">
											<input type="checkbox" id="lpochkAll" ng-model="selectedAll"
											ng-change="checkSlotMsgAll(slotMessageItems,selectedAll)">
											<i></i>
									</label></th>
									<th nowrap data-ng-repeat="column in columnHeader"
										data-ng-class={hide:(!column.visible)}><span
										ng-if="column.columnType == null ">{{column.title}}</span> <!-- <label class="i-checks m-b-none" ng-if="column.columnType != null">
          <input type="checkbox" ng-model="selectedAll" ng-change="checkSlotMsgAll(slotMessageItems,selectedAll)">
         <i></i>
         </label> --></th>
								</tr>
							</thead>
							<tbody>
								<tr ng-repeat="slot in slotMessageLazyList track by $index"
									ng-if="slotMessageLazyList.length>0">
									<td class="width_1"><label class="i-checks m-b-none">
											<input type="checkbox" ng-model="slot.select"
											ng-change="checkSlotMsg(slot.select)"> <i></i>
									</label></td>
									<td nowrap ng-repeat="column in columnHeader "
										data-ng-class={hide:(!column.visible)}><span
										ng-if="column.columnType == null ">{{slot[column.id]}}</span>
										<!--  <label class="i-checks m-b-none" ng-if="column.columnType != null">
          <input type="checkbox" ng-model="slot.select" ng-change="checkSlotMsg(slot.select)">
         <i></i>
         </label> --></td>
								</tr>
							</tbody>
						</table>
					</div>

					<div ng-if="!isBulkView">
						<table
							class="table table-striped b-t b-light table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="width_1"><label class="i-checks m-b-none">
											<input type="checkbox" id="lpochkAll" ng-model="selectedAll"
											ng-change="checkSlotMsgAll(slotMessageItems,selectedAll)">
											<i></i>
									</label></th>
									<th nowrap class="sorting font-size-10"
										data-st-sort="column.id"
										data-ng-repeat="column in columnHeader"
										data-ng-class={hide:(!column.visible)}><span
										ng-if="column.columnType == null " >{{column.title}}</span> <!-- <label class="i-checks m-b-none" ng-if="column.columnType != null">
	         <input type="checkbox" ng-model="selectedAll" ng-change="checkSlotMsgAll(slotMessageItems,selectedAll)">
	        <i></i>
	        </label> --></th>
								</tr>
							</thead>
							<tbody>
								<tr ng-repeat="slot in displayedCollection"
									ng-if="displayedCollection.length>0">
									<td class="width_1"><label class="i-checks m-b-none">
											<input type="checkbox" ng-model="slot.select"
											ng-change="checkSlotMsg(slot.select)"> <i></i>
									</label></td>
									<td nowrap ng-repeat="column in columnHeader"
										data-ng-class={hide:(!column.visible)}><span
										ng-if="column.columnType == null ">{{slot[column.id]}}</span>
										<!--  <label class="i-checks m-b-none" ng-if="column.columnType != null">
	         <input type="checkbox" ng-model="slot.select" ng-change="checkSlotMsg(slot.select)">
	        <i></i>
	        </label> --></td>
								</tr>
							</tbody>
						</table>

						<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
			</div>
		</div>
</div>
</div>
</div>
</form>
</div>

<div infinite-scroll='loadMore()' infinite-scroll-distance='2'>
	<img ng-repeat='image in images'
		ng-src='http://placehold.it/225x250&text={{image}}'>
</div>

<div class="col-md-5" style="font-size: 14px; padding: 0; color: red;">
	<span> &nbsp;&nbsp;&nbsp;* Use Port Code instead of Port ISO
		Code in the uploading excel</span><br>
</div>
<script type="text/ng-template" id="fileModal">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
   <a href="assets/docs/Slot_Message_Sample_New.xls" class="control-label">Download sample excel file <b style="color: red;font-size: 13px;">New!</b></a>
   <button class="btn btn-info" type="button" ng-click="uploadSlotMessage()">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>


<script type="text/ng-template" id="varianceModal">
<div class="wrapper-md" style="padding:0;">
	<div class="panel panel-default panel-default-form" style="margin-bottom:0;">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>FLS Slot Variance View (Upload Pending)</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<div class="row">
				<article class="col-sm-12">
					<div class="panel-body">
						<form class="form-horizontal" name="flsSlotVarianceForm" novalidate>
							<div class="row">
								<div class="col-lg-12">
									<div class="col-sm-12 col-md-4 col-lg-4">
										<div class="form-group">
											<label class="col-md-5 control-label">Vessel</label>
											<div class="col-md-7">
												<label class="control-label">{{loadingSummaryView.vessel}}</label>
											</div>
										</div>
									</div>
									<div class="col-sm-12 col-md-4 col-lg-4">
										<div class="form-group">
											<label class="col-md-5 control-label">Voyage</label>
											<div class="col-md-7">
												<label class="col-md-15 control-label text-left">{{loadingSummaryView.voyage}}</label>
											</div>
										</div>
									</div>
								</div>
							</div>
							<div class="table-responsive" style="max-height: 500px; overflow: auto;">
								<table style="width: 100%" align=center>
									<tr>
										<td>
											<table bgcolor=white>
												<tr>
													<td>
														<table cellspacing="0" cellpadding="0" bordercolor="#808080" border="1" bgcolor="#ffffff">
															<tr class="subcolor">
																<td class="text-center" rowspan=2><span class=bold>S.NO</span></td>
																<td class="text-center" rowspan=2><span class=bold>CUST.</span></td>
																<td	class="text-center" rowspan=2><span class=bold>STACK</span></td>
																<td class="text-center" rowspan=2><span class=bold>POL</span></td>
																<td class="text-center" rowspan=2><span class=bold>POD</span></td>
																<td class="text-center" rowspan=2><span class=bold>FPOD</span></td>
																<td class="text-center" rowspan=2><span class=bold>SLOT</span></td>
																<td class="text-center" rowspan=2><span class=bold>SUB SLOT</span></td>
																<td class="text-center" rowspan=2><span class=bold>BL NO.</span></td>
																<td class="text-center" rowspan=2><span class=bold>CONT. MAPPING</span></td>
																<th class="text-center" colspan=19><span class="bold">LOADING</span></th>
																<th colspan=2 class="text-center"><span class="bold">L - TOTAL</span></th>
																<th class="text-center" colspan=19><span class="bold">SLOT MSG</span></th>
																<th colspan=2 class="text-center"><span class="bold">S - TOTAL</span></th>
																<th class="text-center" colspan=19><span class="bold">VARIANCE</span></th>
																<th colspan=2 class="text-center"><span class="bold">V - TOTAL</span></th>
															</tr>
															<tr class="subcolor">
																<!-- LOADING -->
																<td class="text-center padding-both-side-2"><span class="bold">M20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">M40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">D20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">D40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">R20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">R40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">OOG20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">OOG40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">RI20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">RI40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">DI20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">DI40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">MI20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">MI40</span></td>																	
																<td class="text-center padding-both-side-2"><span class="bold">IM5120</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">IM5140</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">FLX20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">FLX40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">WEIGHT</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">20's</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">40's</span></td>
																<!-- SLOT MESSAGE -->
																<td class="text-center padding-both-side-2"><span class="bold">M20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">M40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">D20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">D40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">R20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">R40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">OOG20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">OOG40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">RI20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">RI40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">DI20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">DI40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">MI20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">MI40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">IM5120</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">IM5140</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">FLX20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">FLX40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">WEIGHT</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">20's</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">40's</span></td>
																<!-- SLOT VARIANCE -->
																<td class="text-center padding-both-side-2"><span class="bold">M20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">M40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">D20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">D40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">R20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">R40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">OOG20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">OOG40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">RI20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">RI40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">DI20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">DI40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">MI20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">MI40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">IM5120</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">IM5140</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">FLX20</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">FLX40</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">WEIGHT</span></td>									
																<td class="text-center padding-both-side-2"><span class="bold">20's</span></td>
																<td class="text-center padding-both-side-2"><span class="bold">40's</span></td>
															</tr>

															<tr data-ng-repeat="objValues in varianceRows">
																<td class='padding-both-side-2'>{{objValues.sNo}}</td>
																<td class='padding-both-side-2'>{{objValues.cust}}</td>
																<td class='padding-both-side-2'>{{objValues.stack}}</td>
																<td class='padding-both-side-2'>{{objValues.pol}}</td>
																<td class='padding-both-side-2'>{{objValues.pod}}</td>
																<td class='padding-both-side-2'>{{objValues.fpod}}</td>
																<td class='padding-both-side-2'>{{objValues.slot}}</td>
																<td class='padding-both-side-2'>{{objValues.subSlot}}</td>
																<td class='padding-both-side-2'>{{objValues.blNo}}</td>
																<td class='padding-both-side-2'>{{objValues.needContMap}}</td>
																<td class='text-right padder' >{{objValues.lm20}}</td>
																<td class='text-right padder' >{{objValues.lm40}}</td>
																<td class='text-right padder' >{{objValues.ld20}}</td>
																<td class='text-right padder' >{{objValues.ld40}}</td>
																<td class='text-right padder' >{{objValues.lr20}}</td>
																<td class='text-right padder' >{{objValues.lr40}}</td>
																<td class='text-right padder' >{{objValues.lo20}}</td>
																<td class='text-right padder' >{{objValues.lo40}}</td>
																<td class='text-right padder' >{{objValues.lri20}}</td>
																<td class='text-right padder' >{{objValues.lri40}}</td>
																<td class='text-right padder' >{{objValues.ldi20}}</td>
																<td class='text-right padder' >{{objValues.ldi40}}</td>
																<td class='text-right padder' >{{objValues.lmi20}}</td>
																<td class='text-right padder' >{{objValues.lmi40}}</td>
																<td class='text-right padder' >{{objValues.lim5120}}</td>
																<td class='text-right padder' >{{objValues.lim5140}}</td>
																<td class='text-right padder' >{{objValues.lflexi20}}</td>
																<td class='text-right padder' >{{objValues.lflexi40}}</td>
																<td class='text-right padder' >{{objValues.lweight}}</td>
																<td class='text-right padder' >{{objValues.lt20}}</td>
																<td class='text-right padder' >{{objValues.lt40}}</td>
																<td class='text-right padder' >{{objValues.sm20}}</td>
																<td class='text-right padder' >{{objValues.sm40}}</td>
																<td class='text-right padder' >{{objValues.sd20}}</td>
																<td class='text-right padder' >{{objValues.sd40}}</td>
																<td class='text-right padder' >{{objValues.sr20}}</td>
																<td class='text-right padder' >{{objValues.sr40}}</td>
																<td class='text-right padder' >{{objValues.so20}}</td>
																<td class='text-right padder' >{{objValues.so40}}</td>
																<td class='text-right padder' >{{objValues.sri20}}</td>
																<td class='text-right padder' >{{objValues.sri40}}</td>
																<td class='text-right padder' >{{objValues.sdi20}}</td>
																<td class='text-right padder' >{{objValues.sdi40}}</td>
																<td class='text-right padder' >{{objValues.smi20}}</td>
																<td class='text-right padder' >{{objValues.smi40}}</td>
																<td class='text-right padder' >{{objValues.sim5120}}</td>
																<td class='text-right padder' >{{objValues.sim5140}}</td>
																<td class='text-right padder' >{{objValues.sflexi20}}</td>
																<td class='text-right padder' >{{objValues.sflexi40}}</td>	
																<td class='text-right padder' >{{objValues.sweight}}</td>																
																<td class='text-right padder' >{{objValues.st20}}</td>
																<td class='text-right padder' >{{objValues.st40}}</td>
																<td class='text-right padder' >{{objValues.vm20}}</td>
																<td class='text-right padder' >{{objValues.vm40}}</td>
																<td class='text-right padder' >{{objValues.vd20}}</td>
																<td class='text-right padder' >{{objValues.vd40}}</td>
																<td class='text-right padder' >{{objValues.vr20}}</td>
																<td class='text-right padder' >{{objValues.vr40}}</td>
																<td class='text-right padder' >{{objValues.vo20}}</td>
																<td class='text-right padder' >{{objValues.vo40}}</td>
																<td class='text-right padder' >{{objValues.vri20}}</td>
																<td class='text-right padder' >{{objValues.vri40}}</td>
																<td class='text-right padder' >{{objValues.vdi20}}</td>
																<td class='text-right padder' >{{objValues.vdi40}}</td>
																<td class='text-right padder' >{{objValues.vmi20}}</td>
																<td class='text-right padder' >{{objValues.vmi40}}</td>
																<td class='text-right padder' >{{objValues.vim5120}}</td>
																<td class='text-right padder' >{{objValues.vim5140}}</td>
																<td class='text-right padder' >{{objValues.vflexi20}}</td>
																<td class='text-right padder' >{{objValues.vflexi40}}</td>	
																<td class='text-right padder' >{{objValues.vweight}}</td>																
																<td class='text-right padder' >{{objValues.vt20}}</td>
																<td class='text-right padder' >{{objValues.vt40}}</td>
															</tr>
														</table>
													</td>
												</tr>
											</table>
										</td>
									</tr>
								</table>
							</div>
							<div class="form-actions">
								<div class="row">
									<button class="btn btn-danger" ng-click="closeThisDialog()" type="button">
										<i class="fa fa-times"></i> Close & Fix File
									</button>
								</div>
							</div>
						</form>
					</div>
				</article>
			</div>
		</div>
	</div>
</div>
</script>

<script type="text/javascript">
    $(document).ready(function() {
        $('[data-toggle="popover"]').popover();
    });
</script>
