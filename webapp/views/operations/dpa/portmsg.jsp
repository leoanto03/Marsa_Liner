<style>
.table {
	height: 400px;
}

.contDiv {
	width: 100%;
	padding: auto;
	margin: auto;
	height: 400px;
}

.heaaderDiv {
	width: 100%;
	overflow: auto;
	height: 400px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="app.salesmarketing.pricing.transquotation">DPA</a>
				</li>
				<li><a x-ui-sref="app.salesmarketing.pricing.transquotation">Port
						Message</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="portmsgform" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">VESSEL<span
									style="color: red">*</span></label>
								<div class="col-md-7">
									<selectivity list="vesselList" property="portmsg.vessel"
										id="vessel_id" name="vessel_id" ng-model="portmsg.vessel"
										validation="required" friendly-name="VESSEL"
										form-name="portmsgform"></selectivity>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">
									<selectivity list="portList" property="portmsg.pod" id="pod_id"
										name="pod_id" ng-model="portmsg.pod" friendly-name="POD"
										form-name="portmsgform"></selectivity>

								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">VOYAGE<span
									style="color: red">*</span></label>
								<div class="col-md-7">
									<selectivity list="voyageList" property="portmsg.voyage"
										id="voyage_id" name="voyage_id" ng-model="portmsg.voyage"
										validation="required" friendly-name="VOYAGE"
										form-name="portmsgform"></selectivity>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">CONTAINER NO</label>
								<div class="col-md-7">
									<input type="text" name="containerNo"
										ng-model="portmsg.containerNo" class="form-control">
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-5 control-label">POL<span
								style="color: red">*</span></label>
							<div class="col-md-7">
								<selectivity list="portList" property="portmsg.pol" id="pol_id"
									name="pol_id" ng-model="portmsg.pol" validation="required"
									friendly-name="POL" form-name="portmsgform"></selectivity>

							</div>
						</div>
					</div>
				</div>
				 <div class="row text-center">
					<div class="row">
						<div class="col-md-12 ">
							<button class="btn btn-success" type="button" tooltip="Search"
								ng-click="submit(portmsg)">
								<i class="fa fa-search"></i> Search
							</button>
							<button class="btn btn-info" type="button" tooltip="Reset"
								ng-click="reset()">
								<i class="fa fa-undo"></i>Reset
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<div class="wrapper-md" ng-if="rowdata.length!=0">
	<div class="panel panel-default panel-default-form">
		<form name="userForm" class="form-horizontal" novalidate>
			<div class="col-sm-12 col-md-12 col-lg-12">
				<br>
			</div>
			<div class="row book-widget-row">
				<div class="col-sm-12 col-md-3 col-lg-3">
					<div class="form-group">
						<label class="col-md-5 control-label">Mlo</label>
						<div class="col-md-7">
							<selectivity list="mloList" property="dmlo" id="dmlo_id"></selectivity>
						</div>
					</div>
				<!-- 	<div class="form-group">
						<label class="col-md-5 control-label">Search</label>
						<div class="col-md-7">
							<input type="text" class="form-control" placeholder="Search"
								ng-model="search[queryBy]">
						</div>
					</div> -->
				</div>
				<div class="col-sm-12 col-md-3 col-lg-3">
					<div class="form-group">
						<label class="col-md-5 control-label">FT Mlo</label>
						<div class="col-md-7">
							<input type="text" name="dftMlo" class="form-control"
								ng-model="dftmlo">
						</div>
					</div>
				<!-- 	<div class="form-group">
						<label class="col-md-5 control-label">Search By</label>
						<div class="col-md-7">
							<select ng-model="queryBy" class="form-control"
								ng-change="changeSearch(queryBy)">
								<option value="$"></option>
								<option value="mlo">MLO</option>
								<option value="ftMlo">FTMLO</option>
								<option value="stack">STACK</option>
								<option value="slotact">SLOT AC</option>
								<option value="containerNo">CONTAINER NO</option>
								<option value="size">SIZE</option>
								<option value="isoCode">ISO CODE</option>
								<option value="contType">TYPE</option>
								<option value="pol">POL</option>
								<option value="pod">POD</option>
								<option value="fpod">FPOD</option>
								<option value="pot">POT</option>
								<option value="weight">WEIGHT</option>
								<option value="slotLoss">SLOT LOSS</option>
							</select>
						</div>
					</div> -->
				</div>
				<div class="col-sm-12 col-md-3 col-lg-3">
					<div class="form-group">
						<label class="col-md-5 control-label">Slot</label>
						<div class="col-md-7">
							<selectivity list="slotList" property="slot" id="slot_id"></selectivity>
						</div>
					</div>
				</div>
			</div>
			<!--   <scrollable-table watch="rowdata"> -->
			<!-- <div class="contDiv">
			  <div class="heaaderDiv"> -->
			  <div class="panel panel-default panel-default-list"
			st-table="mydata" st-safe-src="rowdata">
			<%@include file="/views/layout/panel-header.jsp"%>
			<table class="table table-striped table-bordered" fixed-header>
				<thead>
					<tr>
          				<th>SL NO</th>
						<th>MLO</th>
						<th>MAPPING MLO</th>
						<th>STACK</th>
						<th>SLOT AC</th>
						<th>SUB SLOT</th>
						<th>CONTAINER NO</th>
						<th>SIZE</th>
						<th>ISO CODE</th>
						<th>TYPE</th>
						<th>POL</th>
						<th>POD</th>
						<th>FPOD</th>
						
						<th>WEIGHT</th>
						<th>OG</th>
						<th>SLOT LOSS</th>
						<th>REMARKS</th>
					</tr>
				</thead>
				<tbody>
				<!--  <div quick-ng-repeat="item in list" quick-repeat-list="items">
                {{ item.id }}, {{ item.fact() }}, {{ item.summ() }}, {{ item.heavy(1000) }}
            </div> -->
					<tr ng-repeat="(trIndex, response) in mydata  | limitTo: display_limit"   buffered-scroll="increaseLimit();"
						ng-class="{warning :response.ftMlo == '' && $index % 2 == 0 , danger :response.ftMlo == '' && $index % 2 != 0}">
		<td>{{trIndex+1}}</td>			<!-- 	| filter:search -->
      <td>{{response.mlo}}</td>
						<td>
							<div class="form-group">
								<!-- ng-class="{ 'has-error': userForm.ftMlo.$invalid }" -->
							<input type="text"
									ng-value="response.mlo== dmlo && response.slotact == slot ? response.ftMlo=dftmlo.toUpperCase():response.ftMlo=response.ftMlo"
									name="ftMlo" class="form-control" ng-model="response.ftMlo"
									ng-class="{{colorforinvalid}}" uppercase required> 
									
								<!-- 	<input type="text"									
									name="ftMlo" class="form-control" ng-model="response.ftMlo"
									ng-class="{{colorforinvalid}}" uppercase required>
									
									
 -->


							</div>
						</td>
						<td>{{ response.stack }}</td>
						<td><input type="text" 	
									name="slotact" class="form-control" ng-model="response.slotact"
								 > </td>
						<td><input type="text" 	
									name="subslot" class="form-control" ng-model="response.subslot"
								 > </td>
						<td>{{ response.containerNo }}</td>
						<td>{{ response.size }}</td>
						<td>{{ response.isoCode }}</td>
						<td>{{ response.contType }}</td>
						<td>{{ response.pol }}</td>
						<td>{{ response.pod }}</td>
						<td>{{ response.fpod }}</td>
						
						<td>{{ response.weight }}</td>
						<td>{{ response.og }}</td>
						<td >{{ response.slotLoss }}</td>
						<td><Textarea name="name" class="form-control"
								ng-model="response.remarks" /></td>
					</tr>
				</tbody>
			</table>
</div>
			<!--   </scrollable-table> -->

			<div class="row ">
				<div class="col-md-12 text-center">
					<button class="btn btn-success text-center" type="button" id="save"
						tooltip="Save" ng-click="submitForm(userForm,userForm.$valid)">
						<i class="fa fa-plus"></i> Save
					</button>
				</div>
			</div>
		</form>
	</div>
</div>
