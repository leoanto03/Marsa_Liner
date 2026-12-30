
<style>
#container {
    height:100%;
    width:100%;
}

.padding-number-align 
{
padding: 1px 3px !important;
}


</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
 <%@include file="/views/layout/panel-header-form.jsp"%>
 <!--  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li><a>Sales And Marketing</a></li>
    <li><a x-ui-sref="app.master.vessel">Customer Service Department</a></li>
    <li><a x-ui-sref="app.salesmarketing.transhipmentbooking.editAdd"> Transhipment Booking Request </a></li>
    <li><a x-ui-sref="app.salesmarketing.transhipmentbooking.edit">Add</a></li>
   </ol> -->
  </div>
  <div class="panel-body">
   <form class="form-horizontal" name="transbookingForm" role="form" 
     ng-submit="saveBooking(transbookingForm,transBooking)" novalidate >
    <div class="row book-widget-row">
     <div class="col-lg-3">
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">Booking Dt</label>       
           <div class="col-md-7">
               <div class='input-group date datetimepick' >
                 <input type="text" class="form-control" ng-model="transBooking.bookReqDt" placeholder="dd/mm/yyyy" id="bookReqDt" 
                     value="{{transBooking.bookReqDt}}" />
                  <span class="input-group-addon">
                     <span class="glyphicon glyphicon-calendar"></span>
                  </span>
              </div>
          </div>
       </div>
      </fieldset>
     </div>
     <div class="col-md-3">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label">Vessel</label>
        <div class="col-md-6 inputGroupContainer">
   <selectivity  list="vesselList" property="transBooking.vesselId" id="vesselId" object="vessel"></selectivity>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-md-3 ">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label">Voyage</label>
        <div class="col-md-6">
   <selectivity list="voyageList" property="transBooking.voyageNo" id="voyageNo"></selectivity>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-md-3 ">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label">Service</label>
        <div class="col-md-7">
   <label class="col-md-7 control-label text-left">{{transBooking.sectorId}}</label>
        </div>
       </div>
      </fieldset>
     </div>
    </div>
       <div class="row book-widget-row">
     <div class="col-md-3">
      <fieldset>
   <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label">Slot</label>
             <div class="col-md-6 ">
       <selectivity list="slotList" property="transBooking.slot" id="slot"></selectivity>
        </div> 
       </div>
      </fieldset>
     </div>
     <div class="col-md-3 ">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label">Transhipment</label>
           <div class="col-md-6 ">
           <select  class="form-control" property = "transBooking.transhipmentSelect">
           <option value="1">1</option>
          <option value="2">2</option>
          <option value="3">3</option>
          <option value="4">4</option>
      </select>
      
        </div>
       </div>
      </fieldset>
     </div>

    </div>
  <div class="well book-widget-well">
    <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <div style="overflow: scroll; height: 260px; width: 100% ;overflow-x: hidden;overflow-y: hidden">
       <div id="transbookingHandson" class="handsontable"></div>
      </div>
     </div>
    </div>
      <div class="row">
      <div class=" col-md-4">
       <button class="btn btn-primary " type="button" id="addRow" style="margin-top: 9px;">
        <i class="fa fa-plus"></i>
        Add row
       </button>
       <button class="btn btn-danger " type="button" id="deleteRow" style="margin-top: 9px;">
        <i class="fa fa-trash-o"></i>
        Delete Row
       </button>
      </div>
       <div class=" col-md-8">
     <div class="table-responsive" style="width: 600px;margin-top: 9px;margin-left: 212px;">
      <table class="table-bordered ">
          <thead>
        <tr>
        <th class = "width_5 subTable-brs">TOTAL CONT'S</th>
        <th  class = "width_5 subTable-brs">TOTAL 20'S</th>
        <th  class = "width_5 subTable-brs">TOTAL 40'S</th>
        <th  class = "width_5 subTable-brs">TOTAL TEUS</th>
        <th class = "width_5 subTable-brs">TOTAL LADEN</th>
        <th class = "width_5 subTable-brs"> EMPTY CONT'S</th>
        </tr>
       </thead>
       <tbody>
        <tr>
            <td class="width_6 subTable-brs padding-number-align text-right"><span ng-if="cont">{{cont}}</span><span ng-if="!cont">0</span></td>
             <td class="width_6 subTable-brs padding-number-align text-right"><span ng-if="twenty">{{twenty}}</span><span ng-if="!twenty">0</span></td>
             <td class="width_6 subTable-brs padding-number-align text-right"><span ng-if="fourty">{{fourty}}</span><span ng-if="!fourty">0</span></td>
              <td class="width_6 subTable-brs padding-number-align text-rights"><span ng-if="totals">{{totals}}</span><span ng-if="!totals">0</span></td>
              <td class="width_6 subTable-brs padding-number-align text-right"><span ng-if="laden">{{laden}}</span><span ng-if="!laden">0</span></td>
              <td class="width_6 subTable-brs padding-number-align text-right"><span ng-if="mdcont">{{mdcont}}</span><span ng-if="!mdcont">0</span></td>
        </tr>
       </tbody>
       </table>
     </div>
     </div>
    </div>
   </div>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <button class="btn btn-success " type="submit" ng-if="!transBooking.isEdit" >
       <i class="fa fa-save"></i> Save
      </button>
      <button class="btn btn-success " type="submit" ng-click="validated=true" ng-if="transBooking.isEdit"
       type="submit">
       <i class="fa fa-save"></i> Update
      </button>
      <button class="btn btn-danger m" type="button" id="cancel" ng-click="cancel();">
       <i class="fa fa-close"></i> Cancel
      </button>
     </div>
    </div>
   </div>
    <div class="row">
    <div class="col-md-6">
   <div class="table-responsive" style="width: 500px;margin-left: 31px;margin-top: 21px;">
      <table class="table table-striped table-hover">
       <tbody>
        <tr>
           <th class="subTable-brs text-center" colspan=5 >Vessel Capacity({{transBooking.sectorId}}) - {{vesselcapacity}}</th>
         </tr>
  
       <tr>
         <th rowspan=2 class="subTable-brs text-center">Slot</th>
         <th rowspan=2 class="subTable-brs">Allocation Teus</tbk_summaryh>
         <th colspan=3 class="text-center subTable-brs">Utilization Teus</th></tr>
        <tr>
         <th class="subTable-brs text-center">Total Teus</th>
         <th class="subTable-brs text-center">Weight</th>
         <th class="subTable-brs text-center"> % </th>
        </tr>  
         <tr>
         <td class="width_8 subTable-brs"></td>
         <td class="width_6 subTable-brs"></td>
         <td class="width_6 subTable-brs">{{totals}}</td>
         <td class="width_6 subTable-brs">{{weight}}</td>
         <td class="width_6 subTable-brs">{{percentage}}</td>
        </tr> 
         <tr>
         <td class="subTable-brs">Priority Loading</td>
         <td class="subTable-brs"></td>
         <td class="subTable-brs text-center" colspan="3">{{priorityloading}}</td>
        </tr>
         <tr>
         <td class="subTable-brs">Total Utilized</td>
         <td class="width_6 subTable-brs"></td>
         <td  class="subTable-brs text-center" colspan="3">{{totalutilized}}</td>
        </tr>
       </tbody>
      </table>
   </div>
   </div>
   <div class="col-md-4" style="width: 500px;margin-left: 31px;margin-top: 21px;">
       <canvas id="bar" class="chart chart-bar" data="data" labels="labels" series="series" options="options"></canvas>
     </div>
  </div>
     </form>
  </div>
  </div>
  </div>
 