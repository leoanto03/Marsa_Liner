
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
    <ol class="breadcrumb padding-left-0">
    <li>
     <a> Finance </a>
    </li>
    <li>
     <a>Control Screen</a>
    </li>
     <li>
     <a>Tariff</a>
    </li>
    <li>
     <a>Port Tariff Detail</a>
    </li>
   </ol>
  </div>
   <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <ul class="nav nav-tabs"  ng-init="tab = 0" role="tablist" >
         <li  ng-class="{active:tab===0}" style="background: gray">
    <a href ng-click="tab =  0"  aria-controls="home" role="tab" data-toggle="tab">Details</a></li>
    <li  ng-class="{active:tab===1}" ng-show="port != '' && port !=undefined " style="background: gray">
    <a href ng-click="tab =  1"  aria-controls="home" role="tab" data-toggle="tab">{{port}}</a>
    </li>
   
  </ul>
  <br>
  <div ng-show="tab == 1">
   <div style="overflow: scroll; height: auto; width: 100% ;overflow-x:hidden;overflow-y:hidden">
              <div id="detailsdata" class="handsontable" ></div></div>
        </div>
  <div ng-show="tab == 0">
   <form class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Vessel</label>
        <div class="col-md-7">
           <selectivity list="vesselList" property="vessel" id="vessel_id" object="porttariffs.vessel"  ng-if="!edit"></selectivity>
       
         <label class="col-md-5 control-label" ng-if="edit">{{vessel}}</label>
         
        </div>
       </div>
  
       <div class="form-group">
        <label class="col-md-5 control-label">Arrival Time</label>
        <div class="col-md-7">
         <div class="input-group input-append date" id="arrivalDateTime">
          <input type="text" class="form-control " name="arrivalDate" id="arrivalDate" ng-model="porttariff.arrivalDate" placeholder='dd/mm/yyyy HH:mm' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
       <!--   <input type="datetime-local" class="form-control input-sm" name="validFrom" data-ng-model="porttariff.arrivalDate" required> -->
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">TOTAL HRS.</label>
        <div class="col-md-7 inputGroupContainer">
         <input type="text" class="form-control input-sm" placeholder=" 0 " ng-model="porttariff.nohrs" ng-blur="nohrschange()">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">HATCH COVER MOVES</label>
        <div class="col-md-7 inputGroupContainer">
         <input type="text" class="form-control input-sm" placeholder=" 0 " ng-model="porttariff.hatchcover" ng-blur="hatchcoverchange()">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">NUMBER OF MOVES</label>
        <div class="col-md-7 inputGroupContainer">
         <input type="text" class="form-control input-sm" placeholder=" 0 " ng-model="porttariff.nomoves" >
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">TOTAL TUG BERTHING</label>
        <div class="col-md-7 inputGroupContainer">
         <input type="text" class="form-control input-sm" placeholder=" 0 " ng-model="porttariff.tugBerthNo" ng-blur="tugBerthNochange()">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">DISCHARGE TONS</label>
        <div class="col-md-7 inputGroupContainer">
         <input type="text" class="form-control input-sm" placeholder=" 0 " ng-model="porttariff.discTons">
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Voyage</label>
        <div class="col-md-7 ">
        <!--  <select class="form-control input-sm" id="voyage" ng-model="porttariff.voyage" ng-options="c.voyageCode for c in voyageList"
          ng-change="onSelectVoyage(porttariff.voyage)">
          <option value="" selected="selected">Select</option>
         </select> -->
          <selectivity list="voyageList" property="voyage" id="voyage_id" object="porttariffs.voyage" ng-if="!edit"></selectivity>
          
         <label class="col-md-5 control-label" ng-if="edit">{{voyage}}</label>
         
         
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Exchange Rate</label>
        <div class="col-md-7">
         <input type="text" class="form-control input-sm" placeholder=" 0.0 " ng-model="porttariff.exchangeRate">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Berthing Time</label>
        <div class="col-md-7">
            <div class="input-group input-append date" id="berthedDateTime">
          <input type="text" class="form-control " name="berthedDate" id="berthedDate" ng-model="porttariff.berthedDate" placeholder='dd/mm/yyyy HH:mm'  />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
         
       <!--   <input type="datetime-local" class="form-control input-sm" name="validFrom" data-ng-model="porttariff.berthedDate" value="1996-12-19T16:39:57"  required> -->
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">LOA</label>
        <div class="col-md-7">
         <input type="text" class="form-control input-sm" placeholder=" 0 " ng-model="porttariff.loa">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">GRT</label>
        <div class="col-md-7">
         <input type="text" class="form-control input-sm" placeholder=" 0 " ng-model="porttariff.grt" ng-blur="grtchange()">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">TUG BERTHING HRS.</label>
        <div class="col-md-7">
         <input type="text" class="form-control input-sm" placeholder=" 0 " ng-model="porttariff.tugHrsBerth" >
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">TOTAL TUG UNBERTHING</label>
        <div class="col-md-7">
         <input type="text" class="form-control input-sm" placeholder=" 0 " ng-model="porttariff.tugUnberthNo" ng-blur="tugUnberthNochange()">
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Port Code</label>
        <div class="col-md-6 inputGroupContainer">
        <selectivity list="portList" property="port" id="port_id" object="porttariffs.port" ng-if="!edit"></selectivity>
         <label class="col-md-5 control-label" ng-if="edit">{{port}}</label>
         
      <!--    <select class="form-control input-sm" id="port" ng-model="porttariff.port" ng-options="c.portCode for c in  portList" ng-change="onSelectPort(porttariff.port)">
          <option value="" selected="selected">Select</option>
         </select> -->
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Currency</label>
        <div class="col-md-6 inputGroupContainer">
         <input type="text" class="form-control input-sm" placeholder=" USD " ng-model="porttariff.currency">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Departure Time</label>
        <div class="col-md-6">
         <div class="input-group input-append date" id="departureDateTime">
          <input type="text" class="form-control " name="departureDate" id="departureDate" ng-model="porttariff.departureDate" placeholder='dd/mm/yyyy HH:mm'  />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
         <!-- <input type="datetime-local" class="form-control input-sm" name="validFrom" data-ng-model="porttariff.departureDate" required> -->
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">NRT</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm" placeholder=" 0 " ng-model="porttariff.nrt"  ng-blur="nrtchange()">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">GEAR BOX USED</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm" placeholder=" 0 " ng-model="porttariff.gearbox" ng-blur="gearboxchange()">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">TUG UNBERTHING HRS.</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm" placeholder=" 0 " ng-model="porttariff.tugHrsUnberth">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">LOAD TONS.</label>
        <div class="col-md-6">
         <input type="text" class="form-control input-sm" placeholder=" 0 " ng-model="porttariff.loadtons">
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <!-- ngIf: !edit -->
       <button class="btn btn-success ng-scope" type="button" ng-if="!edit" ng-click="onSubmit(porttariff)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button class="btn btn-success ng-scope" type="button" ng-if="edit" ng-click="onSubmit(porttariff)">
        <i class="fa fa-save"></i>
        Update
       </button>
    
       <button class="btn btn-danger" ng-click="cancel()" type="button">
        <i class="fa fa-close"></i>
        Cancel
       </button>
      <!--  <button class="btn btn-info" ng-click="testCalculation()" type="button" data-target="#basicModal">Test Calculation</button> -->
       <!--  <a href="#" class="btn btn-lg btn-success" data-toggle="modal" data-target="#basicModal">Test Calculation</a> -->
      </div>
     </div>
    </div>
   </form>
   </div>
  </div>
 </div>
</div>
